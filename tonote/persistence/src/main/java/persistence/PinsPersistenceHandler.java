package persistence;

import db.SqliteHandler;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.ArrayList;

/** A class for handling the persistence of pinned notes. */
public final class PinsPersistenceHandler extends SqliteHandler {

  /** Creates a new PinsPersistenceHandler with the default file path. */
  public PinsPersistenceHandler() {
    super();
  }

  /**
   * Creates a new PinsPersistenceHandler with a custom file path.
   *
   * @param filePath the path to the pins file
   * @param seedDb whether to seed the database with initial data
   */
  public PinsPersistenceHandler(Path filePath, boolean seedDb) {
    super(filePath, seedDb);
  }

  /**
   * Adds a pin to the pins file.
   *
   * @param noteId the id of the note to pin
   * @param userId the id of the user who is pinning the note
   * @return true if the pin was added successfully, false otherwise
   */
  public boolean addPin(int noteId, int userId) {
    if (noteId <= 0 || userId <= 0) {
      return false;
    }

    try (var conn = getConnection();
        var stmt = conn.prepareStatement("INSERT INTO pins (note_id, user_id) VALUES (?, ?)")) {
      stmt.setInt(1, noteId);
      stmt.setInt(2, userId);
      int rowsAffected = stmt.executeUpdate();
      return rowsAffected > 0;
    } catch (SQLException e) {
      System.out.println("An error occurred while writing a pin: " + e.getMessage());
    }
    return false;
  }

  /**
   * Retrieves all pinned notes for a given user ID.
   *
   * @param userId the id of the user whose pinned notes to retrieve
   * @return a list of all pinned note IDs for the given user ID
   */
  public ArrayList<Integer> getPinnedIdsByUserId(int userId) {
    if (userId <= 0) {
      return new ArrayList<>();
    }

    String sql =
        """
        SELECT *
        FROM pins
        WHERE user_id = ?
        """;

    ArrayList<Integer> pinnedIds = new ArrayList<>();

    try (var conn = getConnection();
        var stmt = conn.prepareStatement(sql)) {
      stmt.setInt(1, userId);
      try (var rs = stmt.executeQuery()) {
        while (rs.next()) {
          pinnedIds.add(rs.getInt("note_id"));
        }
      }
    } catch (SQLException e) {
      System.out.println("An error occurred while retrieving pinned notes: " + e.getMessage());
    }
    return pinnedIds;
  }

  /**
   * Checks if a note is pinned by a user.
   *
   * @param noteId the id of the note to check
   * @param userId the id of the user to check
   * @return true if the note is pinned by the user, false otherwise
   */
  public boolean isPinned(int noteId, int userId) {
    if (noteId <= 0 || userId <= 0) {
      return false;
    }

    try (var conn = getConnection();
        var stmt = conn.prepareStatement("SELECT * FROM pins WHERE note_id = ? AND user_id = ?")) {
      stmt.setInt(1, noteId);
      stmt.setInt(2, userId);
      try (var rs = stmt.executeQuery()) {
        return rs.next();
      }
    } catch (SQLException e) {
      System.out.println("An error occurred while checking if a note is pinned: " + e.getMessage());
    }
    return false;
  }

  /**
   * Removes a pin from the pins file.
   *
   * @param noteId the id of the note to unpin
   * @param userId the id of the user who is unpinning the note
   * @return true if the pin was removed successfully, false otherwise
   */
  public boolean removePin(int noteId, int userId) {
    if (noteId <= 0 || userId <= 0) {
      return false;
    }

    try (var conn = getConnection();
        var stmt = conn.prepareStatement("DELETE FROM pins WHERE note_id = ? AND user_id = ?")) {
      stmt.setInt(1, noteId);
      stmt.setInt(2, userId);
      int rowsAffected = stmt.executeUpdate();
      return rowsAffected > 0;
    } catch (SQLException e) {
      System.out.println("An error occurred while removing a pin: " + e.getMessage());
    }
    return false;
  }
}
