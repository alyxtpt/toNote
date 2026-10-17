package dataaccess;

import core.Note;
import core.User;

/** Interface for accessing ToNote data. */
public interface ToNoteAccess {
  // User related methods

  /**
   * Logs in a user with the given email and password.
   *
   * @param email the user's email
   * @param password the user's password
   * @return the logged-in user, or null if login failed
   */
  User login(String email, char[] password);

  /**
   * Registers a new user with the given email and password.
   *
   * @param email the user's email
   * @param password the user's password
   * @return true if registration was successful, false otherwise
   */
  boolean register(String email, char[] password);

  // Note related methods

  /**
   * Adds a note to the database.
   *
   * @param note the note to add
   * @return the ID of the added note
   */
  int addNote(Note note);

  /**
   * Updates a note in the database.
   *
   * @param note the note to update
   * @return true if the note was updated successfully, false otherwise
   */
  boolean updateNote(Note note);

  /**
   * Deletes a note from the database.
   *
   * @param note the note to delete
   * @return true if the note was deleted successfully, false otherwise
   */
  boolean deleteNote(Note note);

  // Pin related methods

  /**
   * Adds a pin to a note.
   *
   * @param noteId the ID of the note
   * @param userId the ID of the user
   * @return true if the pin was added, false otherwise
   */
  boolean addPin(int noteId, int userId);

  /**
   * Removes a pin from a note.
   *
   * @param noteId the ID of the note
   * @param userId the ID of the user
   * @return true if the pin was removed, false otherwise
   */
  boolean removePin(int noteId, int userId);
}
