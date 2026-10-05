package persistence;

import core.User;
import db.SqliteHandler;
import java.nio.file.Path;
import java.sql.SQLException;
import java.time.Instant;

/** A class for handling the persistence of users. */
public class UserPersistenceHandler extends SqliteHandler {

  /** Creates an instance of the UserPersistenceHandler. */
  public UserPersistenceHandler() {
    super();
  }

  /**
   * Creates an instance of the UserPersistenceHandler with a custom file path.
   *
   * @param filePath the path to the database
   * @param seedDb whether to seed the database with initial data
   */
  public UserPersistenceHandler(Path filePath, boolean seedDb) {
    super(filePath, seedDb);
  }

  /**
   * Adds a user to the database, sets the user's ID, and returns the user's ID.
   *
   * @param user the user to add
   * @return the ID of the added user, or -1 if the user was not added successfully
   */
  private int addUser(User user) {
    if (user == null) {
      return -1;
    }

    String sql =
        "INSERT INTO users (email, password_hash, created_at) VALUES (?, ?, ?) RETURNING id";

    try (var conn = getConnection();
        var stmt = conn.prepareStatement(sql)) {
      stmt.setString(1, user.getEmail());
      stmt.setString(2, user.getPasswordHash());
      stmt.setString(3, user.getCreatedAt().toString());
      try (var rs = stmt.executeQuery()) {
        if (rs.next()) {
          int userId = rs.getInt("id");
          user.setId(userId);
          return userId;
        }
      }
    } catch (SQLException e) {
      System.out.println("An error occurred while adding a user: " + e.getMessage());
    }
    return -1;
  }

  /**
   * Retrieves a user from the database by email.
   *
   * @param email the email of the user to retrieve
   * @return the User object, or null if the user was not found
   */
  public User getUserByEmail(String email) {
    try (var conn = getConnection();
        var stmt = conn.prepareStatement("SELECT * FROM users WHERE email = ?")) {
      stmt.setString(1, email);
      var rs = stmt.executeQuery();
      if (rs.next()) {
        NotePersistenceHandler notePersistenceHandler =
            new NotePersistenceHandler(this.dbPath, false);
        PinsPersistenceHandler pinsPersistenceHandler =
            new PinsPersistenceHandler(this.dbPath, false);

        return new User(
            rs.getInt("id"),
            rs.getString("email"),
            rs.getString("password_hash"),
            Instant.parse(rs.getString("created_at")),
            notePersistenceHandler.getNotesByAuthorId(rs.getInt("id")),
            pinsPersistenceHandler.getPinnedIdsByUserId(rs.getInt("id")));
      }
    } catch (SQLException e) {
      System.out.println("An error occurred while retrieving a user: " + e.getMessage());
    }
    return null;
  }

  /**
   * Deletes a user from the database by email.
   *
   * @param email the email of the user to delete
   * @return true if the user was deleted successfully, false otherwise
   */
  public boolean deleteUserByEmail(String email) {
    if (email == null || email.isEmpty()) {
      return false;
    }

    try (var conn = getConnection();
        var stmt = conn.prepareStatement("DELETE FROM users WHERE email = ?")) {
      stmt.setString(1, email);
      int rowsAffected = stmt.executeUpdate();
      return rowsAffected > 0;
    } catch (SQLException e) {
      System.out.println("An error occurred while deleting a user: " + e.getMessage());
    }
    return false;
  }

  /**
   * Attempts to log in with given email and password.
   *
   * @param email the email from login
   * @param password the password from login
   * @return true if the user is logged in successfully
   */
  public boolean login(String email, char[] password) {
    User user = getUserByEmail(email);

    return user.comparePassword(password);
  }

  /**
   * Registers a new user.
   *
   * @param email the email from registration
   * @param password the password from registration
   * @return true if the user was registered successfully
   */
  public boolean register(String email, char[] password) {
    User newUser = new User(email, password);
    int userId = addUser(newUser);

    if (userId == -1) {
      return false;
    }

    return true;
  }
}
