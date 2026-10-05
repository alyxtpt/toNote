package persistence;

import core.Note;
import java.nio.file.Path;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** A test class for the PinsPersistenceHandler. */
public class PinsPersistenceHandlerTest {
  private static final Path dbPath = Path.of(System.getProperty("user.home"), ".tonote", "test.db");
  private NotePersistenceHandler notePersistenceHandler = new NotePersistenceHandler(dbPath, true);
  private PinsPersistenceHandler pinsPersistenceHandler = new PinsPersistenceHandler(dbPath, true);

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
            java.sql.DriverManager.getConnection(
                String.format("jdbc:sqlite:%s", dbPath.toAbsolutePath()));
        var stmt = conn.createStatement()) {
      stmt.execute("DROP TABLE IF EXISTS pins");
    } catch (Exception e) {
      Assertions.fail("Failed to deinitialize the test environment: " + e.getMessage());
    }
  }

  @Test
  public void testAddPins() {
    Note note = makeNote();
    notePersistenceHandler.addNote(note);
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.addPin(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));

    // Test invalid inputs
    Assertions.assertFalse(pinsPersistenceHandler.addPin(-1, note.getAuthorId()));
    Assertions.assertFalse(pinsPersistenceHandler.addPin(note.getId(), -1));
    Assertions.assertFalse(pinsPersistenceHandler.addPin(-1, -1));

    pinsPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testRemovePin() {
    Note note = makeNote();
    notePersistenceHandler.addNote(note);
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.addPin(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.removePin(note.getId(), note.getAuthorId()));
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));

    // Test invalid inputs
    Assertions.assertFalse(pinsPersistenceHandler.removePin(-1, note.getAuthorId()));
    Assertions.assertFalse(pinsPersistenceHandler.removePin(note.getId(), -1));
    Assertions.assertFalse(pinsPersistenceHandler.removePin(-1, -1));

    pinsPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testMultipleWritePins() {
    Note note = makeNote();
    notePersistenceHandler.addNote(note);
    Assertions.assertTrue(pinsPersistenceHandler.addPin(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
    Assertions.assertFalse(pinsPersistenceHandler.addPin(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
    pinsPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testMultipleRemovePins() {
    Note note = makeNote();
    notePersistenceHandler.addNote(note);
    Assertions.assertTrue(pinsPersistenceHandler.addPin(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.removePin(note.getId(), note.getAuthorId()));
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
    Assertions.assertFalse(pinsPersistenceHandler.removePin(note.getId(), note.getAuthorId()));
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
    pinsPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testPinnedIdsByUserId() {
    Note note1 = makeNote();
    notePersistenceHandler.addNote(note1);
    Note note2 = makeNote();
    note2.setTitle("Test Note 2");
    notePersistenceHandler.addNote(note2);
    Assertions.assertTrue(pinsPersistenceHandler.addPin(note1.getId(), note1.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.addPin(note2.getId(), note2.getAuthorId()));
    Assertions.assertEquals(
        3,
        pinsPersistenceHandler
            .getPinnedIdsByUserId(note1.getAuthorId())
            .size()); // 1 pinned note from the test database + 2 pinned notes added in this test

    // Test invalid inputs
    Assertions.assertEquals(0, pinsPersistenceHandler.getPinnedIdsByUserId(-1).size());

    pinsPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testIsPinned() {
    Note note = makeNote();
    notePersistenceHandler.addNote(note);

    // Test invalid inputs
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(-1, note.getAuthorId()));
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(note.getId(), -1));
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(-1, -1));

    pinsPersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testSqlExceptionHandling() {
    deinitialize();

    // Attempt to add a pin, which should fail due to the missing table
    Note note = makeNote();
    notePersistenceHandler.addNote(note);
    Assertions.assertFalse(pinsPersistenceHandler.addPin(note.getId(), note.getAuthorId()));

    // Attempt to remove a pin, which should fail due to the missing table
    Assertions.assertFalse(pinsPersistenceHandler.removePin(note.getId(), note.getAuthorId()));

    // Attempt to check if a note is pinned, which should fail due to the missing table
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));

    // Attempt to get pinned IDs by user ID, which should fail due to the missing table
    Assertions.assertEquals(
        0, pinsPersistenceHandler.getPinnedIdsByUserId(note.getAuthorId()).size());

    pinsPersistenceHandler.resetDatabase(true);
  }
}
