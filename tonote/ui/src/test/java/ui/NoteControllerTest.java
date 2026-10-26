package ui;

import core.Note;
import core.User;
import dataaccess.DirectToNoteAccess;
import java.time.LocalDate;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

/** UI tests for {@link NoteController}. */
public class NoteControllerTest extends ApplicationTest {
  private ListView<Note> notesListView;
  private ListView<Note> pinnedNotesListView;
  private TextField titleField;
  private TextArea contentArea;
  private TextField searchBar;
  private User user;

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
    NoteController.setToNoteAccess(new DirectToNoteAccess(true));

    clearAndSetUserData();

    NoteController controller = new NoteController();

    FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Note.fxml"));
    loader.setControllerFactory(type -> controller);
    Parent root = loader.load();

    controller.setUser(user);

    notesListView = (ListView<Note>) root.lookup("#notesListView");
    pinnedNotesListView = (ListView<Note>) root.lookup("#pinnedNotesListView");
    titleField = (TextField) root.lookup("#titleField");
    contentArea = (TextArea) root.lookup("#contentArea");
    searchBar = (TextField) root.lookup("#searchBar");

    stage.setScene(new Scene(root));
    stage.show();
  }

  /** Resets the test database so no data is left behind after each test. */
  @AfterEach
  public void cleanup() {
    clearAndSetUserData();
  }

  private void clearAndSetUserData() {
    User persistedUser =
        NoteController.toNoteAccess.login("user1@stud.ntnu.no", "password1".toCharArray());
    for (int pinnedId : persistedUser.getPinnedIds()) {
      NoteController.toNoteAccess.removePin(pinnedId, persistedUser.getId());
    }
    for (Note note : persistedUser.getNoteList()) {
      NoteController.toNoteAccess.deleteNote(note);
    }

    user = NoteController.toNoteAccess.login("user1@stud.ntnu.no", "password1".toCharArray());
  }

  private List<Integer> persistedPinIds() {
    User persistedUser =
        NoteController.toNoteAccess.login("user1@stud.ntnu.no", "password1".toCharArray());
    return persistedUser.getPinnedIds();
  }

  private void setDate(String pickerId, LocalDate date) {
    DatePicker picker = lookup(pickerId).queryAs(DatePicker.class);
    interact(() -> picker.setValue(date));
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
    Assertions.assertEquals("Test title number 1", notesListView.getItems().get(1).getTitle());
    Assertions.assertEquals("Test title number 2", notesListView.getItems().get(0).getTitle());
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

    int noteId = notesListView.getItems().get(0).getId();
    User updatedUser =
        NoteController.toNoteAccess.login("user1@stud.ntnu.no", "password1".toCharArray());
    Note savedNote =
        updatedUser.getNoteList().getNotes().stream()
            .filter(n -> n.getId() == noteId)
            .findFirst()
            .orElse(null);

    Assertions.assertEquals("Persisted title", savedNote.getTitle());
    Assertions.assertEquals("This content should be persisted", savedNote.getContent());
    Assertions.assertEquals(updatedUser.getId(), savedNote.getAuthorId());
  }

  @Test
  public void testPinPersistence() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Pinned note");
    clickOn("#pinNoteButton");

    int noteId = pinnedNotesListView.getItems().get(0).getId();
    Assertions.assertTrue(persistedPinIds().contains(noteId));
  }

  @Test
  public void testUnpinRemovesPersistedPin() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Pinned then unpinned note");
    clickOn("#pinNoteButton");
    int noteId = pinnedNotesListView.getItems().get(0).getId();

    clickOn("#pinNoteButton");

    Assertions.assertFalse(persistedPinIds().contains(noteId));
  }

  @Test
  public void testDeletingRemovesNoteAndPinRecord() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("This will be pinned and then deleted");
    clickOn("#pinNoteButton");

    int noteId = pinnedNotesListView.getItems().get(0).getId();
    Assertions.assertTrue(persistedPinIds().contains(noteId));

    clickOn("#deleteNoteButton");

    Assertions.assertFalse(persistedPinIds().contains(noteId));
    User persistedUser =
        NoteController.toNoteAccess.login("user1@stud.ntnu.no", "password1".toCharArray());
    Assertions.assertNull(
        persistedUser.getNoteList().getNotes().stream()
            .filter(n -> n.getId() == noteId)
            .findFirst()
            .orElse(null));
  }

  @Test
  public void testLogOut() {
    clickOn("#avatar");

    Assertions.assertEquals(
        "Email: user1@stud.ntnu.no", lookup("#emailLabel").queryLabeled().getText());
    Assertions.assertEquals(
        "Created at: 01 Jan 2026", lookup("#createdAtLabel").queryLabeled().getText());

    clickOn("#logOutButton");

    Assertions.assertTrue(lookup("#login").tryQuery().isPresent());
  }

  @Test
  public void testSearchNotes() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Title");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Pinned");
    clickOn("#contentArea");
    write("Content");
    clickOn("#pinNoteButton");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("No match");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Title");
    clickOn("#contentArea");
    write("Content");

    Assertions.assertEquals(3, notesListView.getItems().size());
    Assertions.assertEquals(1, pinnedNotesListView.getItems().size());

    clickOn("#searchBar");
    write("title");

    Assertions.assertEquals(2, notesListView.getItems().size());
    Assertions.assertEquals(0, pinnedNotesListView.getItems().size());

    interact(() -> searchBar.clear());
    write("Content");

    Assertions.assertEquals(1, notesListView.getItems().size());
    Assertions.assertEquals(1, pinnedNotesListView.getItems().size());

    interact(() -> searchBar.clear());
    write("Title content");

    Assertions.assertEquals(1, notesListView.getItems().size());
    Assertions.assertEquals(0, pinnedNotesListView.getItems().size());
  }

  @Test
  public void testSortNotes() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("a");
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("c");
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("b");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("e");
    clickOn("#pinNoteButton");
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("f");
    clickOn("#pinNoteButton");

    clickOn("#sortFilterNotesButton");
    clickOn("Created at");

    Assertions.assertEquals("b", notesListView.getItems().get(0).getTitle());
    Assertions.assertEquals("c", notesListView.getItems().get(1).getTitle());
    Assertions.assertEquals("a", notesListView.getItems().get(2).getTitle());
    Assertions.assertEquals("f", pinnedNotesListView.getItems().get(0).getTitle());
    Assertions.assertEquals("e", pinnedNotesListView.getItems().get(1).getTitle());

    clickOn("c");
    clickOn("#contentArea");
    write("content");
    clickOn("#sortFilterNotesButton");
    clickOn("Last updated");

    Assertions.assertEquals("c", notesListView.getItems().get(0).getTitle());
    Assertions.assertEquals("b", notesListView.getItems().get(1).getTitle());
    Assertions.assertEquals("a", notesListView.getItems().get(2).getTitle());

    clickOn("#sortFilterNotesButton");
    clickOn("Alphabetical order");

    Assertions.assertEquals("a", notesListView.getItems().get(0).getTitle());
    Assertions.assertEquals("b", notesListView.getItems().get(1).getTitle());
    Assertions.assertEquals("c", notesListView.getItems().get(2).getTitle());
    Assertions.assertEquals("e", pinnedNotesListView.getItems().get(0).getTitle());
    Assertions.assertEquals("f", pinnedNotesListView.getItems().get(1).getTitle());

    clickOn("Descending");

    Assertions.assertEquals("c", notesListView.getItems().get(0).getTitle());
    Assertions.assertEquals("b", notesListView.getItems().get(1).getTitle());
    Assertions.assertEquals("a", notesListView.getItems().get(2).getTitle());
    Assertions.assertEquals("f", pinnedNotesListView.getItems().get(0).getTitle());
    Assertions.assertEquals("e", pinnedNotesListView.getItems().get(1).getTitle());
  }

  @Test
  public void testFilterNotes() {
    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("First");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Second");

    clickOn("#newNoteButton");
    clickOn("#titleField");
    write("Pinned");
    clickOn("#pinNoteButton");

    Assertions.assertEquals(2, notesListView.getItems().size());
    Assertions.assertEquals(1, pinnedNotesListView.getItems().size());

    final LocalDate today = LocalDate.now();
    final LocalDate yesterday = today.minusDays(1);
    final LocalDate tomorrow = today.plusDays(1);

    clickOn("#sortFilterNotesButton");

    setDate("#createdBefore", today);
    Assertions.assertEquals(2, notesListView.getItems().size());
    Assertions.assertEquals(1, pinnedNotesListView.getItems().size());
    setDate("#createdBefore", yesterday);
    Assertions.assertEquals(0, notesListView.getItems().size());
    Assertions.assertEquals(0, pinnedNotesListView.getItems().size());
    setDate("#createdBefore", null);
    Assertions.assertEquals(2, notesListView.getItems().size());
    Assertions.assertEquals(1, pinnedNotesListView.getItems().size());

    setDate("#createdAfter", today);
    Assertions.assertEquals(2, notesListView.getItems().size());
    Assertions.assertEquals(1, pinnedNotesListView.getItems().size());
    setDate("#createdAfter", tomorrow);
    Assertions.assertEquals(0, notesListView.getItems().size());
    Assertions.assertEquals(0, pinnedNotesListView.getItems().size());
    setDate("#createdAfter", null);
    Assertions.assertEquals(2, notesListView.getItems().size());
    Assertions.assertEquals(1, pinnedNotesListView.getItems().size());

    setDate("#lastUpdatedBefore", yesterday);
    Assertions.assertEquals(0, notesListView.getItems().size());
    Assertions.assertEquals(0, pinnedNotesListView.getItems().size());
    setDate("#lastUpdatedBefore", null);
    Assertions.assertEquals(2, notesListView.getItems().size());
    Assertions.assertEquals(1, pinnedNotesListView.getItems().size());
    setDate("#lastUpdatedAfter", tomorrow);
    Assertions.assertEquals(0, notesListView.getItems().size());
    Assertions.assertEquals(0, pinnedNotesListView.getItems().size());
    setDate("#lastUpdatedAfter", null);

    setDate("#createdBefore", today);
    setDate("#createdAfter", today);
    setDate("#lastUpdatedBefore", today);
    setDate("#lastUpdatedAfter", today);
    Assertions.assertNotNull(lookup("#createdBefore").queryAs(DatePicker.class).getValue());
    Assertions.assertNotNull(lookup("#createdAfter").queryAs(DatePicker.class).getValue());
    Assertions.assertNotNull(lookup("#lastUpdatedBefore").queryAs(DatePicker.class).getValue());
    Assertions.assertNotNull(lookup("#lastUpdatedAfter").queryAs(DatePicker.class).getValue());
    clickOn("Clear dates");
    Assertions.assertNull(lookup("#createdBefore").queryAs(DatePicker.class).getValue());
    Assertions.assertNull(lookup("#createdAfter").queryAs(DatePicker.class).getValue());
    Assertions.assertNull(lookup("#lastUpdatedBefore").queryAs(DatePicker.class).getValue());
    Assertions.assertNull(lookup("#lastUpdatedAfter").queryAs(DatePicker.class).getValue());

    setDate("#createdBefore", yesterday);
    setDate("#createdAfter", today);
    Assertions.assertNull(lookup("#createdBefore").queryAs(DatePicker.class).getValue());
    Assertions.assertEquals(today, lookup("#createdAfter").queryAs(DatePicker.class).getValue());

    setDate("#createdAfter", null);
    setDate("#lastUpdatedAfter", today);
    setDate("#lastUpdatedBefore", yesterday);
    Assertions.assertNull(lookup("#lastUpdatedAfter").queryAs(DatePicker.class).getValue());
    Assertions.assertEquals(
        yesterday, lookup("#lastUpdatedBefore").queryAs(DatePicker.class).getValue());
  }
}
