package ui;

import core.Note;
import java.nio.file.Path;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import persistence.NotePersistenceHandler;
import persistence.PinsPersistenceHandler;

/** UI tests for {@link NoteController}. */
public class NoteControllerTest extends ApplicationTest {
  private ListView<Note> notesListView;
  private ListView<Note> pinnedNotesListView;
  private TextField titleField;
  private TextArea contentArea;
  private NotePersistenceHandler testPersistenceHandler;
  private PinsPersistenceHandler testPinsPersistenceHandler;

  /**
   * This method will set up the application for headless mode.
   *
   * @see App#supportHeadless()
   */
  @BeforeAll
  public static void setupHeadless() {
    App.supportHeadless();
  }

  @Override
  public void start(Stage stage) throws Exception {
    Path testPath = Path.of(System.getProperty("user.home"), ".tonote", "test_data", "notes.json");
    Path testPinPath =
        Path.of(System.getProperty("user.home"), ".tonote", "test_data", "pins.json");
    testPersistenceHandler = new NotePersistenceHandler(testPath);
    testPinsPersistenceHandler = new PinsPersistenceHandler(testPinPath);
    testPersistenceHandler.clearNoteList();
    testPinsPersistenceHandler.clearPins();

    NoteController controller =
        new NoteController(testPersistenceHandler, testPinsPersistenceHandler);

    FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Note.fxml"));
    loader.setControllerFactory(type -> controller);
    Parent root = loader.load();

    notesListView = (ListView<Note>) root.lookup("#notesListView");
    pinnedNotesListView = (ListView<Note>) root.lookup("#pinnedNotesListView");
    titleField = (TextField) root.lookup("#titleField");
    contentArea = (TextArea) root.lookup("#contentArea");

    stage.setScene(new Scene(root));
    stage.show();
  }

  /** Clears the test files after each test so that tests don't interfere with each other. */
  @AfterEach
  public void cleanup() {
    testPersistenceHandler.clearNoteList();
    testPinsPersistenceHandler.clearPins();
  }

  @Test
  public void testCreateNote() {
    clickOn("#newNoteButton");

    clickOn("#titleField");
    write("Test title");

    clickOn("#contentArea");
    write("This is the content for this test note.");

    Assertions.assertEquals("Test title", titleField.getText());
    Assertions.assertEquals("Test title", notesListView.getItems().get(0).getTitle());
    Assertions.assertEquals("This is the content for this test note.", contentArea.getText());
  }

  @Test
  public void testSelectNote() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Test title number 1");
    clickOn("#contentArea");
    write("This is the content for the first test note.");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Very creative second note title");

    clickOn("Test title number 1");

    Assertions.assertEquals("Test title number 1", titleField.getText());
    Assertions.assertEquals("This is the content for the first test note.", contentArea.getText());
  }

  @Test
  public void testTwoIndependentNotes() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Test title number 1");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Test title number 2");

    Assertions.assertEquals(2, notesListView.getItems().size());
    Assertions.assertEquals("Test title number 1", notesListView.getItems().get(0).getTitle());
    Assertions.assertEquals("Test title number 2", notesListView.getItems().get(1).getTitle());
  }

  @Test
  public void testDeleteSelectedNote() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("This note will be deleted");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Second note does have a title");

    clickOn("This note will be deleted");
    clickOn("#deleteNoteButton");

    Assertions.assertEquals(1, notesListView.getItems().size());
    Assertions.assertEquals(
        "Second note does have a title", notesListView.getItems().get(0).getTitle());
  }

  @Test
  public void testPinMovesNoteToPinnedList() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("This note will be pinned");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Unpinned note");

    clickOn("This note will be pinned");
    clickOn("#pinNoteButton");

    Assertions.assertEquals(1, notesListView.getItems().size());
    Assertions.assertEquals(1, pinnedNotesListView.getItems().size());
  }

  @Test
  public void testNotePersistence() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Persisted title");
    clickOn("#contentArea");
    write("This content should be persisted");

    Note savedNote = testPersistenceHandler.readNoteList().getNote(0);
    Assertions.assertEquals("Persisted title", savedNote.getTitle());
    Assertions.assertEquals("This content should be persisted", savedNote.getContent());
  }

  @Test
  public void testPinPersistence() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Pinned note");
    clickOn("#pinNoteButton");

    int noteId = testPersistenceHandler.readNoteList().getNote(0).getId();
    Assertions.assertTrue(testPinsPersistenceHandler.readPinList().contains(noteId));
  }

  @Test
  public void testUnpinRemovesPersistedPin() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Pinned then unpinned note");
    clickOn("#pinNoteButton");
    clickOn("#pinNoteButton");

    int noteId = testPersistenceHandler.readNoteList().getNote(0).getId();
    Assertions.assertFalse(testPinsPersistenceHandler.readPinList().contains(noteId));
  }

  @Test
  public void testDeletingRemovesPinRecord() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("This will be pinned and then deleted");
    clickOn("#pinNoteButton");

    int noteId = testPersistenceHandler.readNoteList().getNote(0).getId();
    Assertions.assertTrue(testPinsPersistenceHandler.readPinList().contains(noteId));

    clickOn("#deleteNoteButton");

    Assertions.assertFalse(testPinsPersistenceHandler.readPinList().contains(noteId));
  }
}
