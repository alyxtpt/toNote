package dataaccess;

import core.Note;
import core.User;
import java.nio.file.Path;
import persistence.NotePersistenceHandler;
import persistence.PinsPersistenceHandler;
import persistence.UserPersistenceHandler;

/** A class for direct access to ToNote data. */
public class DirectToNoteAccess implements ToNoteAccess {
  private final Path testDbPath = Path.of(System.getProperty("user.home"), ".tonote", "test.db");
  private final UserPersistenceHandler userPersistenceHandler;
  private final NotePersistenceHandler notePersistenceHandler;
  private final PinsPersistenceHandler pinsPersistenceHandler;

  /** Creates an instance of the DirectToNoteAccess class. */
  public DirectToNoteAccess(boolean useTestDatabase) {
    if (useTestDatabase) {
      userPersistenceHandler = new UserPersistenceHandler(testDbPath, true);
      notePersistenceHandler = new NotePersistenceHandler(testDbPath, true);
      pinsPersistenceHandler = new PinsPersistenceHandler(testDbPath, true);
    } else {
      userPersistenceHandler = new UserPersistenceHandler();
      notePersistenceHandler = new NotePersistenceHandler();
      pinsPersistenceHandler = new PinsPersistenceHandler();
    }
  }

  @Override
  public User login(String email, char[] password) {
    User user = userPersistenceHandler.getUserByEmail(email);
    if (user != null) {
      if (userPersistenceHandler.login(email, password)) {
        return user;
      }
    }
    return null;
  }

  @Override
  public boolean register(String email, char[] password) {
    return userPersistenceHandler.register(email, password);
  }

  @Override
  public int addNote(Note note) {
    return notePersistenceHandler.addNote(note);
  }

  @Override
  public boolean updateNote(Note note) {
    return notePersistenceHandler.updateNote(note);
  }

  @Override
  public boolean deleteNote(Note note) {
    return notePersistenceHandler.deleteNote(note);
  }

  @Override
  public boolean addPin(int noteId, int userId) {
    return pinsPersistenceHandler.addPin(noteId, userId);
  }

  @Override
  public boolean removePin(int noteId, int userId) {
    return pinsPersistenceHandler.removePin(noteId, userId);
  }
}
