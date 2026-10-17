package rest;

import core.Note;
import core.User;
import dtos.PinRequest;
import dtos.UserAuthRequest;
import java.nio.file.Path;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import persistence.NotePersistenceHandler;
import persistence.PinsPersistenceHandler;
import persistence.UserPersistenceHandler;

/** The controller for the ToNote REST API. */
@RestController
@RequestMapping(ToNoteController.TONOTE_MODEL_SERVICE_PATH)
public class ToNoteController {
  public static final String TONOTE_MODEL_SERVICE_PATH = "tonote";

  // Persistence handlers for users, notes, and pins

  private UserPersistenceHandler userPersistenceHandler;
  private NotePersistenceHandler notePersistenceHandler;
  private PinsPersistenceHandler pinsPersistenceHandler;

  /**
   * Creates a new ToNoteController.
   *
   * @param useTestDatabase true to use a test database, false to use the default database
   */
  public ToNoteController(@Value("${tonote.use-test-database:false}") boolean useTestDatabase) {
    // Initialize the persistence handlers
    if (useTestDatabase) {
      this.userPersistenceHandler =
          new UserPersistenceHandler(
              Path.of(System.getProperty("user.home"), ".tonote", "test.db"), true);
      this.notePersistenceHandler =
          new NotePersistenceHandler(
              Path.of(System.getProperty("user.home"), ".tonote", "test.db"), true);
      this.pinsPersistenceHandler =
          new PinsPersistenceHandler(
              Path.of(System.getProperty("user.home"), ".tonote", "test.db"), true);
    } else {
      this.userPersistenceHandler = new UserPersistenceHandler();
      this.notePersistenceHandler = new NotePersistenceHandler();
      this.pinsPersistenceHandler = new PinsPersistenceHandler();
    }
  }

  // User related endpoints

  /**
   * Logs in a user with the given email and password.
   *
   * @param request the request containing the email and password
   * @return the logged-in user, or null if login failed
   */
  @PostMapping(path = "/login")
  public User login(@RequestBody UserAuthRequest request) {
    User user = userPersistenceHandler.getUserByEmail(request.email());
    if (user != null) {
      if (userPersistenceHandler.login(request.email(), request.password())) {
        return user;
      }
    }
    return null;
  }

  /**
   * Registers a new user with the given email and password.
   *
   * @param request the request containing the email and password
   * @return true if registration was successful, false otherwise
   */
  @PostMapping(path = "/register")
  public boolean register(@RequestBody UserAuthRequest request) {
    return userPersistenceHandler.register(request.email(), request.password());
  }

  // Note related endpoints

  /**
   * Adds a note to the database.
   *
   * @param note the note to add
   * @return the ID of the added note
   */
  @PostMapping(path = "/notes")
  public int addNote(@RequestBody Note note) {
    return notePersistenceHandler.addNote(note);
  }

  /**
   * Updates a note in the database.
   *
   * @param note the note to update
   * @return true if the note was updated successfully, false otherwise
   */
  @PutMapping(path = "/notes")
  public boolean updateNote(@RequestBody Note note) {
    return notePersistenceHandler.updateNote(note);
  }

  /**
   * Deletes a note from the database.
   *
   * @param note the note to delete
   * @return true if the note was deleted successfully, false otherwise
   */
  @DeleteMapping(path = "/notes")
  public boolean deleteNote(@RequestBody Note note) {
    return notePersistenceHandler.deleteNote(note);
  }

  // Pin related endpoints

  /**
   * Adds a pin to a note.
   *
   * @param request the request containing the note ID and user ID
   * @return true if the pin was added, false otherwise
   */
  @PostMapping(path = "/pins")
  public boolean addPin(@RequestBody PinRequest request) {
    return pinsPersistenceHandler.addPin(request.noteId(), request.userId());
  }

  /**
   * Removes a pin from a note.
   *
   * @param request the request containing the note ID and user ID
   * @return true if the pin was removed, false otherwise
   */
  @DeleteMapping(path = "/pins")
  public boolean removePin(@RequestBody PinRequest request) {
    return pinsPersistenceHandler.removePin(request.noteId(), request.userId());
  }
}
