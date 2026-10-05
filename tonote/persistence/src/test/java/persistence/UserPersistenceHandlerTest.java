package persistence;

import core.User;
import java.nio.file.Path;
import java.sql.DriverManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** A test class for the UserPersistenceHandler. */
public class UserPersistenceHandlerTest {

  private static final Path dbPath = Path.of(System.getProperty("user.home"), ".tonote", "test.db");

  private UserPersistenceHandler userPersistenceHandler = new UserPersistenceHandler(dbPath, true);

  /** Creates a new user for testing. */
  private boolean makeUser() {
    return userPersistenceHandler.register("user1@example.com", "password".toCharArray());
  }

  /** Deinitializes the test environment. Used for testing failure scenarios. */
  public void deinitialize() {
    try (var conn =
            DriverManager.getConnection(String.format("jdbc:sqlite:%s", dbPath.toAbsolutePath()));
        var stmt = conn.createStatement()) {
      stmt.execute("DROP TABLE IF EXISTS users");
    } catch (Exception e) {
      Assertions.fail("Failed to deinitialize the test environment: " + e.getMessage());
    }
  }

  @Test
  public void testAddAndGetUser() {
    // Assign ID to user and add to database
    boolean user = makeUser();
    Assertions.assertTrue(user);

    User retrievedUser = userPersistenceHandler.getUserByEmail("user1@example.com");
    Assertions.assertNotNull(retrievedUser);
    Assertions.assertEquals(3, retrievedUser.getId());
    Assertions.assertEquals("user1@example.com", retrievedUser.getEmail());

    // Test invalid input
    Assertions.assertFalse(userPersistenceHandler.register(null, "password".toCharArray()));

    userPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testDeleteUser() {
    boolean user = makeUser();
    Assertions.assertTrue(user);

    boolean deleted = userPersistenceHandler.deleteUserByEmail("user1@example.com");
    Assertions.assertTrue(deleted);

    Assertions.assertFalse(userPersistenceHandler.deleteUserByEmail("user1@example.com"));

    User retrievedUser = userPersistenceHandler.getUserByEmail("user1@example.com");
    Assertions.assertNull(retrievedUser);

    // Test invalid input
    Assertions.assertFalse(userPersistenceHandler.deleteUserByEmail(null));
    Assertions.assertFalse(userPersistenceHandler.deleteUserByEmail(""));

    userPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testLogin() {
    boolean user = makeUser();
    Assertions.assertTrue(user);

    Assertions.assertFalse(
        userPersistenceHandler.login("user1@example.com", "wrongPassword".toCharArray()));
    Assertions.assertTrue(
        userPersistenceHandler.login("user1@example.com", "password".toCharArray()));

    userPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testRegister() {
    boolean user = makeUser();
    Assertions.assertTrue(user);

    Assertions.assertFalse(
        userPersistenceHandler.register("user1@example.com", "password".toCharArray()));
    Assertions.assertTrue(
        userPersistenceHandler.register("new-user@example.com", "password".toCharArray()));

    userPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testSqlExceptionHandling() {
    deinitialize();

    // Attempt to add a user, which should fail due to the missing table
    boolean user =
        userPersistenceHandler.register("new-user@example.com", "password".toCharArray());
    Assertions.assertFalse(user);

    // Attempt to retrieve a user, which should fail due to the missing table
    User retrievedUser = userPersistenceHandler.getUserByEmail("new-user@example.com");
    Assertions.assertNull(retrievedUser);

    // Attempt to delete a user, which should fail due to the missing table
    boolean deleted = userPersistenceHandler.deleteUserByEmail("new-user@example.com");
    Assertions.assertFalse(deleted);

    userPersistenceHandler.resetDatabase(true);
  }
}
