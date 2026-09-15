package persistence;

import core.Note;
import java.nio.file.Path;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** A test class for the PinsPersistenceHandler. */
public class PinsPersistenceHandlerTest {
  private Note note;
  private PinsPersistenceHandler pinsPersistenceHandler =
      new PinsPersistenceHandler(
          Path.of(System.getProperty("user.home"), ".tonote", "test_data", "pins.json"));

  /** Creates a new note for testing. */
  public void makeNote() {
    note = new Note();
    note.setId(1);
    note.setTitle("Test Note");
    note.setContent("This is a test note.");
  }

  /** Cleans up the test environment after each test. */
  @AfterEach
  public void cleanup() {
    pinsPersistenceHandler.clearPins();
  }

  @Test
  public void testWriteAndReadPins() {
    makeNote();
    Assertions.assertFalse(pinsPersistenceHandler.readPinList().contains(note.getId()));
    pinsPersistenceHandler.writePin(note.getId());
    Assertions.assertTrue(pinsPersistenceHandler.readPinList().contains(note.getId()));
  }

  @Test
  public void testRemovePin() {
    makeNote();
    pinsPersistenceHandler.writePin(note.getId());
    Assertions.assertTrue(pinsPersistenceHandler.readPinList().contains(note.getId()));
    pinsPersistenceHandler.removePin(note.getId());
    Assertions.assertFalse(pinsPersistenceHandler.readPinList().contains(note.getId()));
  }

  @Test
  public void testMultipleWritePins() {
    makeNote();
    pinsPersistenceHandler.writePin(note.getId());
    Assertions.assertTrue(pinsPersistenceHandler.readPinList().contains(note.getId()));
    pinsPersistenceHandler.writePin(note.getId());
    Assertions.assertEquals(1, pinsPersistenceHandler.readPinList().size());
  }

  @Test
  public void testMultipleRemovePins() {
    makeNote();
    pinsPersistenceHandler.writePin(note.getId());
    Assertions.assertTrue(pinsPersistenceHandler.readPinList().contains(note.getId()));
    pinsPersistenceHandler.removePin(note.getId());
    Assertions.assertFalse(pinsPersistenceHandler.readPinList().contains(note.getId()));
    pinsPersistenceHandler.removePin(note.getId());
    Assertions.assertEquals(0, pinsPersistenceHandler.readPinList().size());
  }
}
