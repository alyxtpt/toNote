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

  private User makeUser() {
    User user = new User("user1@example.com", "password".toCharArray());
    return user;
  }

  @Test
  public void testAddAndGetUser() {
    // Assign ID to user and add to database
    User user = makeUser();
    int userId = userPersistenceHandler.addUser(user);
    Assertions.assertNotEquals(-1, userId);
    Assertions.assertEquals(userId, user.getId());

    User retrievedUser = userPersistenceHandler.getUserByEmail(user.getEmail());
    Assertions.assertNotNull(retrievedUser);
    Assertions.assertEquals(user.getId(), retrievedUser.getId());
    Assertions.assertEquals(user.getEmail(), retrievedUser.getEmail());
    Assertions.assertEquals(user.getPasswordHash(), retrievedUser.getPasswordHash());
    Assertions.assertEquals(user.getCreatedAt(), retrievedUser.getCreatedAt());
  }

  @Test
  public void testAddNullUser() {
    int userId = userPersistenceHandler.addUser(null);
    Assertions.assertEquals(-1, userId);
  }

  @Test
  public void testDeleteUser() {
    User user = makeUser();
    int userId = userPersistenceHandler.addUser(user);
    Assertions.assertNotEquals(-1, userId);

    boolean deleted = userPersistenceHandler.deleteUserByEmail(user.getEmail());
    Assertions.assertTrue(deleted);

    Assertions.assertFalse(userPersistenceHandler.deleteUserByEmail(user.getEmail()));

    User retrievedUser = userPersistenceHandler.getUserByEmail(user.getEmail());
    Assertions.assertNull(retrievedUser);
  }
}
