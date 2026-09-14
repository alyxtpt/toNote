package core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** Tests for the User class. */
public class UserTest {

  @Test
  public void testConstructor() {
    User user = new User();
    Assertions.assertNotNull(user.getNoteList());
    Assertions.assertNotNull(user.getPinnedNoteList());
    Assertions.assertEquals(0, user.getNoteList().getSize());
    Assertions.assertEquals(0, user.getPinnedNoteList().getSize());
  }

  @Test
  public void testAddNote() {
    User user = new User();
    Note note = new Note();
    note.setId(1);

    user.addNote(note);

    Assertions.assertEquals(1, user.getNoteList().getSize());
    Assertions.assertEquals(note, user.getNoteList().getNote(0));
  }

  @Test
  public void testAddPinnedNote() {
    User user = new User();
    Note note = new Note();
    note.setId(1);

    user.addNote(note);
    user.addPinnedNote(note);

    Assertions.assertEquals(1, user.getPinnedNoteList().getSize());
    Assertions.assertEquals(note, user.getPinnedNoteList().getNote(0));
  }

  @Test
  public void testAddPinnedNoteNotInNoteList() {
    User user = new User();
    Note note = new Note();
    note.setId(1);

    Assertions.assertThrows(
        IllegalArgumentException.class,
        () -> {
          user.addPinnedNote(note);
        });
  }

  @Test
  public void testAddPinnedNoteNull() {
    User user = new User();

    Assertions.assertThrows(
        IllegalArgumentException.class,
        () -> {
          user.addPinnedNote(null);
        });
  }

  @Test
  public void testGetNoteList() {
    User user = new User();
    NoteList noteList = user.getNoteList();

    Assertions.assertNotNull(noteList);
    Assertions.assertEquals(0, noteList.getSize());

    Note note = new Note();
    note.setId(1);
    user.addNote(note);

    Assertions.assertEquals(1, user.getNoteList().getSize());
  }

  @Test
  public void testGetPinnedNoteList() {
    User user = new User();
    NoteList pinnedNoteList = user.getPinnedNoteList();

    Assertions.assertNotNull(pinnedNoteList);
    Assertions.assertEquals(0, pinnedNoteList.getSize());

    Note note = new Note();
    note.setId(1);
    user.addNote(note);
    user.addPinnedNote(note);

    Assertions.assertEquals(1, user.getPinnedNoteList().getSize());
  }
}
