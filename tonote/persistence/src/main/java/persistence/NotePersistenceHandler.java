package persistence;

import core.Note;
import core.NoteList;
import db.SqliteHandler;
import java.nio.file.Path;
import java.sql.SQLException;
import java.time.Instant;

/** A class for handling the persistence of notes. */
public final class NotePersistenceHandler extends SqliteHandler {
  /** Creates an instance of the NotePersistenceHandler. */
  public NotePersistenceHandler() {
    super();
  }

  /**
   * Creates an instance of the NotePersistenceHandler with a custom file path.
   *
   * @param filePath the path to the database
   * @param seedDb whether to seed the database with initial data
   */
  public NotePersistenceHandler(Path filePath, boolean seedDb) {
    super(filePath, seedDb);
  }

  /**
   * This method adds a note to the database and assigns it an ID.
   *
   * @param note the note to add to the database
   * @return the ID of the added note, or -1 if the note was not added successfully
   */
  public int addNote(Note note) {
    if (note == null) {
      return -1;
    }

    try (var conn = getConnection();
        var stmt =
            conn.prepareStatement(
                "INSERT INTO notes (title, content, author_id, created_at, updated_at) VALUES (?,"
                    + " ?, ?, ?, ?) RETURNING id")) {
      stmt.setString(1, note.getTitle());
      stmt.setString(2, note.getContent());
      stmt.setInt(3, note.getAuthorId());
      stmt.setString(4, note.getCreatedAt().toString());
      stmt.setString(5, note.getUpdatedAt().toString());
      try (var rs = stmt.executeQuery()) {
        if (rs.next()) {
          int noteId = rs.getInt("id");
          note.setId(noteId);
          return noteId;
        }
      }
    } catch (SQLException e) {
      System.out.println("An error occurred while adding a note: " + e.getMessage());
    }
    return -1;
  }

  /**
   * This method retrieves a note from the database by its ID.
   *
   * @param noteId the ID of the note to retrieve
   * @return the note if found, null otherwise
   */
  public Note getNoteById(int noteId) {
    String sql =
        """
        SELECT *
        FROM notes n
        WHERE n.id = ?
        """;

    try (var conn = getConnection();
        var stmt = conn.prepareStatement(sql)) {
      stmt.setInt(1, noteId);
      try (var rs = stmt.executeQuery()) {
        if (rs.next()) {
          Note note =
              new Note(
                  rs.getInt("id"),
                  rs.getString("title"),
                  rs.getString("content"),
                  rs.getInt("author_id"),
                  Instant.parse(rs.getString("created_at")),
                  Instant.parse(rs.getString("updated_at")));
          return note;
        }
      }
    } catch (SQLException e) {
      System.out.println("An error occurred while retrieving a note:" + e.getMessage());
    }
    return null;
  }

  /**
   * This method retrieves all notes from the database for a given author ID.
   *
   * @param authorId the ID of the author whose notes to retrieve
   * @return a NoteList containing all notes for the given author ID
   */
  public NoteList getNotesByAuthorId(int authorId) {
    String sql =
        """
        SELECT *
        FROM notes
        WHERE author_id = ?
        """;

    NoteList noteList = new NoteList();

    try (var conn = getConnection();
        var stmt = conn.prepareStatement(sql)) {
      stmt.setInt(1, authorId);
      try (var rs = stmt.executeQuery()) {
        while (rs.next()) {
          Note note =
              new Note(
                  rs.getInt("id"),
                  rs.getString("title"),
                  rs.getString("content"),
                  rs.getInt("author_id"),
                  Instant.parse(rs.getString("created_at")),
                  Instant.parse(rs.getString("updated_at")));
          noteList.addNote(note);
        }
      }
    } catch (SQLException e) {
      System.out.println(
          "An error occurred while retrieving notes by author ID: " + e.getMessage());
    }
    return noteList;
  }

  /**
   * This method updates a note to the database.
   *
   * @param note the note to update to the database
   * @return true if the note was updated successfully, false otherwise
   */
  public boolean updateNote(Note note) {
    if (note == null) {
      return false;
    }

    try (var conn = getConnection();
        var stmt =
            conn.prepareStatement(
                "UPDATE notes SET title = ?, content = ?, updated_at = ? WHERE id = ?")) {
      stmt.setString(1, note.getTitle());
      stmt.setString(2, note.getContent());
      stmt.setString(3, note.getUpdatedAt().toString());
      stmt.setInt(4, note.getId());
      int rowsAffected = stmt.executeUpdate();
      return rowsAffected > 0;
    } catch (SQLException e) {
      System.out.println("An error occurred while updating a note: " + e.getMessage());
    }
    return false;
  }

  /**
   * This method deletes a note from the database.
   *
   * @param note the note to delete from the database
   * @return true if the note was deleted successfully, false otherwise
   */
  public boolean deleteNote(Note note) {
    if (note == null) {
      return false;
    }

    try (var conn = getConnection();
        var stmt = conn.prepareStatement("DELETE FROM notes WHERE id = ?")) {
      stmt.setInt(1, note.getId());
      int rowsAffected = stmt.executeUpdate();
      return rowsAffected > 0;
    } catch (SQLException e) {
      System.out.println("An error occurred while deleting a note: " + e.getMessage());
    }
    return false;
  }
}
