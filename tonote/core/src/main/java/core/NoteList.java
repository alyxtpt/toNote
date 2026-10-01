package core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.stream.Stream;

/** A list of notes. */
public class NoteList implements Iterable<Note> {
  private int id = 0;
  private ArrayList<Note> notes;

  /** Creates a new note list. */
  public NoteList() {
    this.notes = new ArrayList<>();
  }

  /**
   * Returns the id of the note list.
   *
   * @return the id of the note list
   */
  public int getId() {
    return this.id;
  }

  /**
   * Sets the id of the note list.
   *
   * @param id the id of the note list
   */
  public void setId(int id) {
    this.id = id;
  }

  /**
   * Adds a note to the list.
   *
   * @param note the note to add
   * @throws IllegalArgumentException if the note is null
   */
  public void addNote(Note note) {
    if (note == null) {
      throw new IllegalArgumentException("Note cannot be null");
    }

    this.notes.add(note);
  }

  /**
   * Removes a note from the list.
   *
   * @param note the note to remove
   * @throws IllegalArgumentException if the note is null or does not exist in the list
   */
  public void removeNote(Note note) {
    if (note == null) {
      throw new IllegalArgumentException("Note cannot be null");
    }

    Note realNote =
        this.notes.stream().filter(n -> n.getId() == note.getId()).findFirst().orElse(null);

    if (realNote == null) {
      throw new IllegalArgumentException("Note does not exist in the list");
    }

    this.notes.remove(realNote);
  }

  /**
   * Returns the note at the given index.
   *
   * @param index the index of the note to return
   * @return the note at the given index
   * @throws IndexOutOfBoundsException if the index is out of bounds
   */
  public Note getNote(int index) {
    if (index < 0 || index >= this.notes.size()) {
      throw new IndexOutOfBoundsException("Index out of bounds");
    }

    return this.notes.get(index);
  }

  /**
   * Returns the number of notes in the list.
   *
   * @return the number of notes in the list
   */
  public int size() {
    return this.notes.size();
  }

  /**
   * Checks if the list contains the given note.
   *
   * @param note the note to check
   * @return true if the list contains the note, false otherwise
   */
  public boolean contains(Note note) {
    if (note == null) {
      return false;
    }

    return this.notes.stream().anyMatch(n -> n.getId() == note.getId());
  }

  /**
   * Returns an iterator over the notes in the list.
   *
   * @return an iterator over the notes in the list
   */
  @Override
  public Iterator<Note> iterator() {
    return notes.iterator();
  }

  /**
   * Returns a stream over the notes in the list.
   *
   * @return a stream over the notes in the list
   */
  public Stream<Note> stream() {
    return notes.stream();
  }
}
