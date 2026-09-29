package persistence;

import com.google.gson.reflect.TypeToken;
import core.Note;
import core.NoteList;
import java.nio.file.Path;
import java.util.Comparator;

/** A class for handling the persistence of notes. */
public final class NotePersistenceHandler {
  private String notesFileName;
  private Path notesFilePath;

  /** Creates an instance of the NotePersistenceHandler. */
  public NotePersistenceHandler() {
    notesFileName = "notes.json";
    notesFilePath =
        Path.of(System.getProperty("user.home"), ".tonote", "data").resolve(notesFileName);
    JsonFileUtil.createFile(notesFilePath);
  }

  /**
   * Creates an instance of the NotePersistenceHandler with a custom file path.
   *
   * @param filePath the path to the notes file
   */
  public NotePersistenceHandler(Path filePath) {
    if (filePath == null) {
      throw new IllegalArgumentException("File path cannot be null");
    }

    Path fileName = filePath.getFileName();
    if (fileName == null || !fileName.toString().endsWith(".json")) {
      throw new IllegalArgumentException("File path must be a JSON file");
    }

    notesFilePath = filePath;
    notesFileName = fileName.toString();
    JsonFileUtil.createFile(filePath);
  }

  /**
   * This method writes a note to the notes file.
   *
   * @param note the note to write to the notes file
   * @return true if the note was written successfully, false otherwise
   */
  public boolean writeNote(Note note) {
    if (note == null) {
      return false;
    }

    NoteList noteList = readNoteList();

    int maxId = noteList.stream().max(Comparator.comparing(Note::getId)).map(Note::getId).orElse(0);
    note.setId(maxId + 1);
    noteList.addNote(note);

    return JsonFileUtil.writeFile(notesFilePath, noteList);
  }

  /**
   * This method updates a note to the notes file.
   *
   * @param note the note to update to the notes file
   * @return true if the note was updated successfully, false otherwise
   */
  public boolean updateNote(Note note) {
    if (note == null) {
      return false;
    }

    NoteList noteList = readNoteList();
    noteList.removeNote(note);
    noteList.addNote(note);

    return JsonFileUtil.writeFile(notesFilePath, noteList);
  }

  /**
   * This method deletes a note from the notes file.
   *
   * @param note the note to delete from the notes file
   * @return true if the note was deleted successfully, false otherwise
   */
  public boolean deleteNote(Note note) {
    if (note == null) {
      return false;
    }

    NoteList noteList = readNoteList();
    noteList.removeNote(note);

    return JsonFileUtil.writeFile(notesFilePath, noteList);
  }

  /**
   * This method reads the note list from the notes file.
   *
   * @return the note list read from the notes file
   */
  public NoteList readNoteList() {
    NoteList noteList = JsonFileUtil.readFile(notesFilePath, new TypeToken<NoteList>() {});

    if (noteList == null) {
      noteList = new NoteList();
    }

    return noteList;
  }

  /** This method clears the note list. */
  public void clearNoteList() {
    NoteList noteList = new NoteList();
    JsonFileUtil.writeFile(notesFilePath, noteList);
  }
}
