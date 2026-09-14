package core;

/** A user of the application. */
public class User {
  private NoteList noteList;
  private NoteList pinnedNoteList;

  /** Creates a new user. */
  public User() {
    this.noteList = new NoteList();
    this.pinnedNoteList = new NoteList();
  }

  /**
   * Adds a note to the user's note list.
   *
   * @param note the note to add
   */
  public void addNote(Note note) {
    this.noteList.addNote(note);
  }

  /**
   * Adds a note to the user's pinned note list.
   *
   * @param note the note to add
   * @throws IllegalArgumentException if the note does not exist in the user's note list
   */
  public void addPinnedNote(Note note) {
    if (note == null) {
      throw new IllegalArgumentException("Note cannot be null");
    }

    boolean exists = false;
    for (Note n : this.noteList) {
      if (n.getId() == note.getId()) {
        exists = true;
        break;
      }
    }

    if (!exists) {
      throw new IllegalArgumentException("Note does not exist in the user's note list");
    }

    this.pinnedNoteList.addNote(note);
  }

  /**
   * Returns the user's note list.
   *
   * @return the user's note list
   */
  public NoteList getNoteList() {
    return this.noteList;
  }

  /**
   * Returns the user's pinned note list.
   *
   * @return the user's pinned note list
   */
  public NoteList getPinnedNoteList() {
    return this.pinnedNoteList;
  }
}
