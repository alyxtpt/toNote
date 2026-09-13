package persistence;

import core.Note;
import core.NoteList;
import java.nio.file.Path;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** A test class for the NotePersistenceHandler. */
public class NotePersistenceHandlerTest {
  private Note note;
  private NotePersistenceHandler notePersistenceHandler =
      new NotePersistenceHandler(
          Path.of(System.getProperty("user.home"), ".tonote", "test_data", "notes.json"));

  /** Creates a new note for testing. */
  public void makeNote() {
    note = new Note();
    note.setId(1);
    note.setTitle("Test Note");
    note.setContent("This is a test note.");
  }

  /** Cleans up the test environment after each test. */
  @AfterEach
  public void cleanup() {
    notePersistenceHandler.clearNoteList();
  }

  @Test
  public void testWriteAndReadNote() {
    makeNote();
    notePersistenceHandler.writeNote(note);
    Note loadedNote = notePersistenceHandler.readNoteList().getNote(0);
    Assertions.assertEquals(this.note.getId(), loadedNote.getId());
    Assertions.assertEquals(this.note.getTitle(), loadedNote.getTitle());
    Assertions.assertEquals(this.note.getContent(), loadedNote.getContent());
  }

  @Test
  public void testDeleteNote() {
    makeNote();
    notePersistenceHandler.writeNote(note);
    NoteList loadedNoteList = notePersistenceHandler.readNoteList();
    Assertions.assertEquals(1, loadedNoteList.getSize());
    notePersistenceHandler.deleteNote(note);
    loadedNoteList = notePersistenceHandler.readNoteList();
    Assertions.assertEquals(0, loadedNoteList.getSize());
  }

  @Test
  public void testClearNoteList() {
    makeNote();
    notePersistenceHandler.writeNote(note);
    notePersistenceHandler.writeNote(note);
    Assertions.assertEquals(2, notePersistenceHandler.readNoteList().getSize());
    notePersistenceHandler.clearNoteList();
    Assertions.assertEquals(0, notePersistenceHandler.readNoteList().getSize());
  }
}
