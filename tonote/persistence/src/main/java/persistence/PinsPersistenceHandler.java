package persistence;

import com.google.gson.reflect.TypeToken;
import java.nio.file.Path;
import java.util.ArrayList;

/** A class for handling the persistence of pinned notes. */
public final class PinsPersistenceHandler {
  private String pinsFileName;
  private Path pinsFilePath;

  /** Creates a new PinsPersistenceHandler with the default file path. */
  public PinsPersistenceHandler() {
    pinsFileName = "pins.json";
    pinsFilePath =
        Path.of(System.getProperty("user.home"), ".tonote", "data").resolve(pinsFileName);
    JsonFileUtil.createFile(pinsFilePath);
  }

  /**
   * Creates a new PinsPersistenceHandler with a custom file path.
   *
   * @param filePath the path to the pins file
   */
  public PinsPersistenceHandler(Path filePath) {
    if (filePath == null) {
      throw new IllegalArgumentException("File path cannot be null");
    }

    Path fileName = filePath.getFileName();
    if (fileName == null || !fileName.toString().endsWith(".json")) {
      throw new IllegalArgumentException("File path must be a JSON file");
    }

    pinsFilePath = filePath;
    pinsFileName = fileName.toString();
    JsonFileUtil.createFile(filePath);
  }

  /**
   * Writes a pin to the pins file.
   *
   * @param noteId the id of the note to pin
   * @return true if the pin was written successfully, false otherwise
   */
  public boolean writePin(int noteId) {
    if (noteId <= 0) {
      return false;
    }

    ArrayList<Integer> pinList = readPinList();

    if (pinList.contains(noteId)) {
      return false;
    }

    pinList.add(noteId);

    return JsonFileUtil.writeFile(pinsFilePath, pinList);
  }

  /**
   * Removes a pin from the pins file.
   *
   * @param noteId the id of the note to unpin
   * @return true if the pin was removed successfully, false otherwise
   */
  public boolean removePin(int noteId) {
    if (noteId <= 0) {
      return false;
    }

    ArrayList<Integer> pinList = readPinList();

    if (!pinList.contains(noteId)) {
      return false;
    }

    pinList.remove(Integer.valueOf(noteId));

    return JsonFileUtil.writeFile(pinsFilePath, pinList);
  }

  /**
   * Reads the list of pinned notes from the pins file.
   *
   * @return the list of pinned notes
   */
  public ArrayList<Integer> readPinList() {
    ArrayList<Integer> pinList =
        JsonFileUtil.readFile(pinsFilePath, new TypeToken<ArrayList<Integer>>() {});

    if (pinList == null) {
      pinList = new ArrayList<>();
    }

    return pinList;
  }

  /** Clears all pins from the pins file. */
  public void clearPins() {
    ArrayList<Integer> pinList = new ArrayList<>();
    JsonFileUtil.writeFile(pinsFilePath, pinList);
  }
}
