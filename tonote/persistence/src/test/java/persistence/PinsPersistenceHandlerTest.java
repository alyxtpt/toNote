package persistence;

import core.Note;
import java.nio.file.Path;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** A test class for the PinsPersistenceHandler. */
public class PinsPersistenceHandlerTest {
  private NotePersistenceHandler notePersistenceHandler =
      new NotePersistenceHandler(
          Path.of(System.getProperty("user.home"), ".tonote", "test.db"), true);
  private PinsPersistenceHandler pinsPersistenceHandler =
      new PinsPersistenceHandler(
          Path.of(System.getProperty("user.home"), ".tonote", "test.db"), true);

  /** Creates a new note for testing. */
  public Note makeNote() {
    Note note = new Note(1);
    note.setTitle("Test Note");
    note.setContent("This is a test note.");
    note.setAuthorId(1);
    return note;
  }

  @Test
  public void testAddPins() {
    Note note = makeNote();
    notePersistenceHandler.addNote(note);
    Assertions.assertFalse(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.addPin(note.getId(), note.getAuthorId()));
    Assertions.assertTrue(pinsPersistenceHandler.isPinned(note.getId(), note.getAuthorId()));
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
    pinsPersistenceHandler.resetDatabase(true);
  }
}
