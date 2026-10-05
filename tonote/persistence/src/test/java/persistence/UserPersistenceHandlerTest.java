package persistence;

import core.User;
import java.nio.file.Path;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** A test class for the UserPersistenceHandler. */
public class UserPersistenceHandlerTest {
  UserPersistenceHandler userPersistenceHandler =
      new UserPersistenceHandler(
          Path.of(System.getProperty("user.home"), ".tonote", "test.db"), true);

  private boolean makeUser() {
    return userPersistenceHandler.register("user1@example.com", "password".toCharArray());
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
  }

  @Test
  public void testLogin() {
    boolean user = makeUser();
    Assertions.assertTrue(user);

    Assertions.assertFalse(
        userPersistenceHandler.login("user1@example.com", "wrongPassword".toCharArray()));
    Assertions.assertTrue(
        userPersistenceHandler.login("user1@example.com", "password".toCharArray()));
  }

  @Test
  public void testRegister() {
    boolean user = makeUser();
    Assertions.assertTrue(user);

    Assertions.assertFalse(
        userPersistenceHandler.register("user1@example.com", "password".toCharArray()));
    Assertions.assertTrue(
        userPersistenceHandler.register("new-user@example.com", "password".toCharArray()));
  }
}
