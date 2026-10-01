package persistence;

import core.Note;
import java.nio.file.Path;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** A test class for the NotePersistenceHandler. */
public class NotePersistenceHandlerTest {
  private NotePersistenceHandler notePersistenceHandler =
      new NotePersistenceHandler(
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
    notePersistenceHandler.resetDatabase(true);
  }

  @Test
  public void testDeleteNote() {
    Note note = makeNote();
    Assertions.assertNotEquals(-1, notePersistenceHandler.addNote(note));
    Assertions.assertTrue(notePersistenceHandler.deleteNote(note));
    Note loadedNote = notePersistenceHandler.getNoteById(note.getId());
    Assertions.assertNull(loadedNote);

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

    Assertions.assertFalse(notePersistenceHandler.updateNote(null));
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
}
