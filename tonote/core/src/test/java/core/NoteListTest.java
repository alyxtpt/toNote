package core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** Tests for the NoteList class. */
public class NoteListTest {
  @Test
  public void testConstructor() {
    NoteList noteList = new NoteList();
    Assertions.assertEquals(0, noteList.getId());
    Assertions.assertEquals(0, noteList.getSize());
  }

  @Test
  public void testAddNote() {
    NoteList noteList = new NoteList();

    Note note = new Note();
    note.setId(1);
    noteList.addNote(note);

    Assertions.assertEquals(1, noteList.getSize());
    Assertions.assertEquals(note, noteList.getNote(0));

    // Test adding a null note
    Assertions.assertThrows(
        IllegalArgumentException.class,
        () -> {
          noteList.addNote(null);
        });
  }

  @Test
  public void testRemoveNote() {
    NoteList noteList = new NoteList();

    Note note1 = new Note();
    note1.setId(1);
    noteList.addNote(note1);

    Note note2 = new Note();
    note2.setId(2);
    noteList.addNote(note2);

    Assertions.assertEquals(2, noteList.getSize());

    // Remove note1
    noteList.removeNote(note1);
    Assertions.assertEquals(1, noteList.getSize());
    Assertions.assertEquals(note2, noteList.getNote(0));

    // Test removing a null note
    Assertions.assertThrows(
        IllegalArgumentException.class,
        () -> {
          noteList.removeNote(null);
        });

    // Test removing a note that does not exist in the list
    Note nonExistentNote = new Note();
    nonExistentNote.setId(3);
    Assertions.assertThrows(
        IllegalArgumentException.class,
        () -> {
          noteList.removeNote(nonExistentNote);
        });
  }

  @Test
  public void testGetNote() {
    NoteList noteList = new NoteList();

    Note note1 = new Note();
    note1.setId(1);
    noteList.addNote(note1);

    Note note2 = new Note();
    note2.setId(2);
    noteList.addNote(note2);

    Assertions.assertEquals(note1, noteList.getNote(0));
    Assertions.assertEquals(note2, noteList.getNote(1));

    // Test getting a note with an invalid index
    Assertions.assertThrows(
        IndexOutOfBoundsException.class,
        () -> {
          noteList.getNote(-1);
        });

    Assertions.assertThrows(
        IndexOutOfBoundsException.class,
        () -> {
          noteList.getNote(2);
        });
  }

  @Test
  public void testIterator() {
    NoteList noteList = new NoteList();

    Note note1 = new Note();
    note1.setId(1);
    noteList.addNote(note1);

    Note note2 = new Note();
    note2.setId(2);
    noteList.addNote(note2);

    int count = 0;
    for (Note note : noteList) {
      if (count == 0) {
        Assertions.assertEquals(note1, note);
      } else if (count == 1) {
        Assertions.assertEquals(note2, note);
      }
      count++;
    }

    Assertions.assertEquals(2, count);
  }
}
