package ui;

import core.Note;
import core.User;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Popup;
import persistence.NotePersistenceHandler;
import persistence.PinsPersistenceHandler;

/** The controller class for the Note.fxml view. */
public class NoteController extends SuperController {
  @FXML private ListView<Note> notesListView;
  @FXML private ListView<Note> pinnedNotesListView;

  @FXML private TextField titleField;
  @FXML private TextArea contentArea;
  @FXML private Label createdLabel;
  @FXML private Label updatedLabel;
  @FXML private Button pinNoteButton;
  @FXML private Button logOutButton;
  @FXML private Button avatar;

  private ObservableList<Note> notes = FXCollections.observableArrayList();
  private ObservableList<Note> pinnedNotes = FXCollections.observableArrayList();

  private User user;
  private boolean updatingEditor = false;

  private NotePersistenceHandler notePersistenceHandler;
  private PinsPersistenceHandler pinsPersistenceHandler;

  private DateTimeFormatter dateTimeFormatter =
      DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm", Locale.ENGLISH)
          .withZone(ZoneId.systemDefault());

  /** Creates a new NoteController using the default persistence location. */
  public NoteController() {
    this(new NotePersistenceHandler(), new PinsPersistenceHandler());
  }

  /**
   * Creates a new NoteController using the given persistence handlers.
   *
   * @param notePersistenceHandler the note persistence handler to use
   * @param pinsPersistenceHandler the pinned note persistence handler to use
   */
  public NoteController(
      NotePersistenceHandler notePersistenceHandler,
      PinsPersistenceHandler pinsPersistenceHandler) {
    this.notePersistenceHandler = notePersistenceHandler;
    this.pinsPersistenceHandler = pinsPersistenceHandler;
  }

  /** Initializes the notes list and the note-taking interface. */
  @FXML
  public void initialize() {
    notesListView
        .getSelectionModel()
        .selectedItemProperty()
        .addListener(
            (observer, oldNote, newNote) -> {
              if (newNote != null) {
                pinnedNotesListView.getSelectionModel().clearSelection();
              }
              showNote(newNote);
              updatePinButton(newNote);
            });

    pinnedNotesListView
        .getSelectionModel()
        .selectedItemProperty()
        .addListener(
            (observer, oldNote, newNote) -> {
              if (newNote != null) {
                notesListView.getSelectionModel().clearSelection();
              }
              showNote(newNote);
              updatePinButton(newNote);
            });

    titleField
        .textProperty()
        .addListener(
            (observer, oldTitle, newTitle) -> {
              if (updatingEditor) {
                return;
              }
              Note selected = getSelectedNote();
              if (selected == null) {
                return;
              }
              selected.setTitle(newTitle);
              updatedLabel.setText("Updated: " + dateTimeFormatter.format(selected.getUpdatedAt()));
              notePersistenceHandler.updateNote(selected);
              notesListView.refresh();
              pinnedNotesListView.refresh();
            });

    contentArea
        .textProperty()
        .addListener(
            (observer, oldContent, newContent) -> {
              if (updatingEditor) {
                return;
              }
              Note selected = getSelectedNote();
              if (selected == null) {
                return;
              }
              selected.setContent(newContent);
              updatedLabel.setText("Updated: " + dateTimeFormatter.format(selected.getUpdatedAt()));
              notePersistenceHandler.updateNote(selected);
              notesListView.refresh();
              pinnedNotesListView.refresh();
            });

    updatePinButton(null);
  }

  /** Creates a new note and is shown in the list of notes. */
  @FXML
  private void onNewNote() {
    Note note = new Note(user.getId());
    user.addNote(note);
    notes.add(note);
    notePersistenceHandler.addNote(note);

    pinnedNotesListView.getSelectionModel().clearSelection();
    notesListView.getSelectionModel().select(note);
    showNote(note);
    updatePinButton(note);
  }

  /** Deletes the selected note and removes it from the list. */
  @FXML
  private void onDeleteNote() {
    Note selected = getSelectedNote();
    if (selected == null) {
      return;
    }

    user.removeNote(selected);
    if (isPinned(selected)) {
      user.removePinnedNote(selected);
      pinnedNotes.remove(selected);
      pinsPersistenceHandler.removePin(selected.getId(), user.getId());
    } else {
      notes.remove(selected);
    }

    notePersistenceHandler.deleteNote(selected);

    notesListView.getSelectionModel().clearSelection();
    pinnedNotesListView.getSelectionModel().clearSelection();
    showNote(null);
    updatePinButton(null);
  }

  /** Toggles the pinned state of the currently selected note. */
  @FXML
  private void onTogglePin() {
    Note selected = getSelectedNote();
    if (selected == null) {
      return;
    }

    if (isPinned(selected)) {
      user.removePinnedNote(selected);
      pinnedNotes.remove(selected);
      notes.add(selected);
      pinsPersistenceHandler.removePin(selected.getId(), user.getId());

      pinnedNotesListView.getSelectionModel().clearSelection();
      notesListView.getSelectionModel().select(selected);
    } else {
      user.addPinnedNote(selected);
      notes.remove(selected);
      pinnedNotes.add(selected);
      pinsPersistenceHandler.addPin(selected.getId(), user.getId());

      notesListView.getSelectionModel().clearSelection();
      pinnedNotesListView.getSelectionModel().select(selected);
    }

    updatePinButton(selected);
  }

  /** Switches to Main.fxml when logging out. */
  @FXML
  private void onLogout() {
    super.setScene("Main", titleField.getScene());
  }

  /** Creates a popup window when clicking on avatar. */
  @FXML
  private void onAvatarClick() {
    super.newPopup(
        "UserPopup",
        avatar.getScene().getWindow(),
        (UserPopupController controller, Popup popup) -> {
          controller.setUser(user);
          controller.setOnLogout(
              () -> {
                popup.hide();
                onLogout();
              });
        });
  }

  /**
   * Returns the currently selected note from either list view. Priority is given to the pinned
   * notes list. If no pinned note is selected, the selection from the regular notes list is
   * returned.
   *
   * @return the currently selected note, or {@code null} if no note is selected
   */
  private Note getSelectedNote() {
    Note selectedPinned = pinnedNotesListView.getSelectionModel().getSelectedItem();
    if (selectedPinned != null) {
      return selectedPinned;
    }
    return notesListView.getSelectionModel().getSelectedItem();
  }

  /**
   * Checks whether the given note is currently pinned.
   *
   * @param note the note to check
   * @return {@code true} if the note is pinned, otherwise {@code false}
   */
  private boolean isPinned(Note note) {
    return user.getPinnedIds().contains(note.getId());
  }

  /**
   * Updates the pin button visibility and label based on the selected note.
   *
   * @param note the currently selected note, or {@code null} if no note is selected
   */
  private void updatePinButton(Note note) {
    if (note == null) {
      pinNoteButton.setVisible(false);
      pinNoteButton.setManaged(false);
      return;
    }
    pinNoteButton.setVisible(true);
    pinNoteButton.setManaged(true);
    pinNoteButton.setText(isPinned(note) ? "Unpin" : "Pin");
  }

  /**
   * This method updates the title, content and date times on the note editor.
   *
   * @param note The note to show
   */
  private void showNote(Note note) {
    updatingEditor = true;
    if (note == null) {
      titleField.setText("");
      contentArea.setText("");
      createdLabel.setText("Created: -");
      updatedLabel.setText("Updated: -");
    } else {
      titleField.setText(note.getTitle());
      contentArea.setText(note.getContent());
      createdLabel.setText("Created: " + dateTimeFormatter.format(note.getCreatedAt()));
      updatedLabel.setText("Updated: " + dateTimeFormatter.format(note.getUpdatedAt()));
    }
    updatingEditor = false;
  }

  /**
   * This method sets the user field to the user that has logged in.
   *
   * @param user The user that has logged in
   */
  public void setUser(User user) {
    this.user = user;

    notes.clear();
    pinnedNotes.clear();

    List<Integer> pinnedIds = user.getPinnedIds();

    for (Note note : user.getNoteList()) {
      if (pinnedIds.contains(note.getId())) {
        pinnedNotes.add(note);
      } else {
        notes.add(note);
      }
    }

    notesListView.setItems(notes);
    pinnedNotesListView.setItems(pinnedNotes);
  }
}
