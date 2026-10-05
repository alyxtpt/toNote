package persistence;

import core.Note;
import java.nio.file.Path;
import java.sql.DriverManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** A test class for the NotePersistenceHandler. */
public class NotePersistenceHandlerTest {
  private static final Path dbPath = Path.of(System.getProperty("user.home"), ".tonote", "test.db");
  private NotePersistenceHandler notePersistenceHandler = new NotePersistenceHandler(dbPath, true);

  /** Creates a new note for testing. */
  public Note makeNote() {
    Note note = new Note(1);
    note.setTitle("Test Note");
    note.setContent("This is a test note.");
    note.setAuthorId(1);
    return note;
  }

  /** Deinitializes the test environment. Used for testing failure scenarios. */
  public void deinitialize() {
    try (var conn =
            DriverManager.getConnection(String.format("jdbc:sqlite:%s", dbPath.toAbsolutePath()));
        var stmt = conn.createStatement()) {
      stmt.execute("DROP TABLE IF EXISTS notes");
    } catch (Exception e) {
      Assertions.fail("Failed to deinitialize the test environment: " + e.getMessage());
    }
  }

  @Test
  public void testReadNote() {
    Note note = notePersistenceHandler.getNoteById(1);
    Assertions.assertNotNull(note);
    Assertions.assertEquals(1, note.getId());
    Assertions.assertEquals("Note 1", note.getTitle());
    Assertions.assertEquals("Content of note 1", note.getContent());
    Assertions.assertEquals(1, note.getAuthorId());
    Assertions.assertEquals("2026-01-01T11:00:00Z", note.getCreatedAt().toString());
    Assertions.assertEquals("2026-01-01T11:00:00Z", note.getUpdatedAt().toString());
  }

  @Test
  public void testWriteAndReadNote() {
    Assertions.assertEquals(-1, notePersistenceHandler.addNote(null));

    Note note = makeNote();
    int noteId = notePersistenceHandler.addNote(note);
    Assertions.assertNotEquals(-1, noteId);
    Assertions.assertEquals(noteId, note.getId());
    Note loadedNote = notePersistenceHandler.getNoteById(noteId);
    Assertions.assertEquals(noteId, loadedNote.getId());
    Assertions.assertEquals(note.getAuthorId(), loadedNote.getAuthorId());
    Assertions.assertEquals(note.getTitle(), loadedNote.getTitle());
    Assertions.assertEquals(note.getContent(), loadedNote.getContent());
    Assertions.assertEquals(note.getCreatedAt(), loadedNote.getCreatedAt());
    Assertions.assertEquals(note.getUpdatedAt(), loadedNote.getUpdatedAt());

    // Test invalid input
    Assertions.assertNull(notePersistenceHandler.getNoteById(-1));

    notePersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testDeleteNote() {
    Note note = makeNote();
    Assertions.assertNotEquals(-1, notePersistenceHandler.addNote(note));
    Assertions.assertTrue(notePersistenceHandler.deleteNote(note));
    Note loadedNote = notePersistenceHandler.getNoteById(note.getId());
    Assertions.assertNull(loadedNote);

    // Test double deletion and invalid input
    Assertions.assertFalse(notePersistenceHandler.deleteNote(note));
    Assertions.assertFalse(notePersistenceHandler.deleteNote(null));

    notePersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testUpdateNote() {
    Note note = makeNote();
    Assertions.assertNotEquals(-1, notePersistenceHandler.addNote(note));
    note.setTitle("Updated Test Note");
    note.setContent("This is an updated test note.");
    boolean isUpdated = notePersistenceHandler.updateNote(note);
    Assertions.assertTrue(isUpdated);
    Note loadedNote = notePersistenceHandler.getNoteById(note.getId());
    Assertions.assertEquals(note.getId(), loadedNote.getId());
    Assertions.assertEquals(note.getAuthorId(), loadedNote.getAuthorId());
    Assertions.assertEquals(note.getTitle(), loadedNote.getTitle());
    Assertions.assertEquals(note.getContent(), loadedNote.getContent());
    Assertions.assertEquals(note.getCreatedAt(), loadedNote.getCreatedAt());
    Assertions.assertEquals(note.getUpdatedAt(), loadedNote.getUpdatedAt());

    // Test invalid input
    Assertions.assertFalse(notePersistenceHandler.updateNote(null));
    Assertions.assertFalse(notePersistenceHandler.updateNote(makeNote()));

    notePersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testGetNotesByAuthorId() {
    Note note1 = makeNote();
    Note note2 = makeNote();
    notePersistenceHandler.addNote(note1);
    notePersistenceHandler.addNote(note2);
    var notes = notePersistenceHandler.getNotesByAuthorId(note1.getAuthorId());
    Assertions.assertEquals(
        4, notes.size()); // 2 notes from the test database + 2 notes added in this test
    Assertions.assertTrue(notes.contains(note1));
    Assertions.assertTrue(notes.contains(note2));
    notePersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testSqlExceptionHandling() {
    deinitialize();
    Note note = makeNote();
    Assertions.assertEquals(-1, notePersistenceHandler.addNote(note));
    Assertions.assertNull(notePersistenceHandler.getNoteById(1));
    Assertions.assertFalse(notePersistenceHandler.updateNote(note));
    Assertions.assertFalse(notePersistenceHandler.deleteNote(note));
    var notes = notePersistenceHandler.getNotesByAuthorId(note.getAuthorId());
    Assertions.assertEquals(0, notes.size());

    notePersistenceHandler.resetDatabase(true);
  }
}
