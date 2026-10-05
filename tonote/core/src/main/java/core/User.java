package core;

import java.time.Instant;
import java.util.ArrayList;
import security.PasswordAuthentication;

/** A user of the application. */
public class User {
  /** Database fields. */
  private int id;

  private String email;
  private String passwordHash;
  private Instant createdAt;

  private NoteList noteList;
  private ArrayList<Integer> pinnedIds;

  private PasswordAuthentication passwordAuthentication = new PasswordAuthentication();

  /** Creates a new user. */
  public User(String email, char[] password) {
    this.id = -1;
    this.email = email;
    this.passwordHash = passwordAuthentication.hash(password);
    this.createdAt = Instant.now();
    this.noteList = new NoteList();
    this.pinnedIds = new ArrayList<>();
  }

  /** Recreates a user from the database. */
  public User(
      int id,
      String email,
      String passwordHash,
      Instant createdAt,
      NoteList noteList,
      ArrayList<Integer> pinnedIds) {
    this.id = id;
    this.email = email;
    this.passwordHash = passwordHash;
    this.createdAt = createdAt;
    if (noteList == null) {
      this.noteList = new NoteList();
    } else {
      this.noteList = noteList;
    }
    if (pinnedIds == null) {
      this.pinnedIds = new ArrayList<>();
    } else {
      this.pinnedIds = pinnedIds;
    }
  }

  /**
   * Returns the user's ID.
   *
   * @return the user's ID
   */
  public int getId() {
    return this.id;
  }

  /**
   * Sets the user's ID.
   *
   * @param id the user's ID
   */
  public void setId(int id) {
    this.id = id;
  }

  /**
   * Returns the user's email.
   *
   * @return the user's email
   */
  public String getEmail() {
    return this.email;
  }

  /**
   * Sets the user's email.
   *
   * @param email the user's email
   */
  public void setEmail(String email) {
    this.email = email;
  }

  /**
   * Returns the user's password hash.
   *
   * @return the user's password hash
   */
  public String getPasswordHash() {
    return this.passwordHash;
  }

  /**
   * Sets the user's password hash.
   *
   * @param passwordHash the user's password hash
   */
  public void setPasswordHash(String passwordHash) {
    this.passwordHash = passwordHash;
  }

  /**
   * Returns the user's creation time.
   *
   * @return the user's creation time
   */
  public Instant getCreatedAt() {
    return this.createdAt;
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

    this.pinnedIds.add(note.getId());
  }

  /**
   * Removes a note to the user's note list.
   *
   * @param note the note to remove
   */
  public void removeNote(Note note) {
    this.noteList.removeNote(note);
  }

  /**
   * Removes a note to the user's pinned note list.
   *
   * @param note the note to remove
   * @throws IllegalArgumentException if the note does not exist in the user's note list
   */
  public void removePinnedNote(Note note) {
    if (note == null) {
      throw new IllegalArgumentException("Note cannot be null");
    }

    if (!this.pinnedIds.remove(Integer.valueOf(note.getId()))) {
      throw new IllegalArgumentException("Note does not exist in the user's note list");
    }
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
  public ArrayList<Integer> getPinnedIds() {
    return this.pinnedIds;
  }

  /**
   * Returns whether the user's password is equal to the password given.
   *
   * @param password the password in login
   * @return true if the authentication succeeds
   */
  public boolean comparePassword(char[] password) {
    return passwordAuthentication.authenticate(password, passwordHash);
  }
}
