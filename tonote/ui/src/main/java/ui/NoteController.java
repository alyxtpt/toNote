package ui;

import core.Note;
import core.NoteList;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import persistence.NotePersistenceHandler;

/** The controller class for the Note.fxml view. */
public class NoteController {
  @FXML private ListView<Note> notesListView;

  @FXML private TextField titleField;

  @FXML private TextArea contentArea;

  @FXML private Label createdLabel;

  @FXML private Label updatedLabel;

  private NoteList noteList = new NoteList();
  private ObservableList<Note> notes = FXCollections.observableArrayList();

  private NotePersistenceHandler persistenceHandler = new NotePersistenceHandler();

  private DateTimeFormatter dateTimeFormatter =
      DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm").withZone(ZoneId.systemDefault());

  /** Initializes the notes list and the note-taking interface. */
  @FXML
  public void initialize() {
    noteList = persistenceHandler.readNoteList();

    for (Note note : noteList) {
      notes.add(note);
    }

    notesListView.setItems(notes);

    notesListView
        .getSelectionModel()
        .selectedItemProperty()
        .addListener((observer, oldNote, newNote) -> showNote(newNote));

    titleField
        .textProperty()
        .addListener(
            (observer, oldTitle, newTitle) -> {
              Note selected = notesListView.getSelectionModel().getSelectedItem();
              if (selected == null) {
                return;
              }
              selected.setTitle(newTitle);
              updatedLabel.setText("Updated: " + dateTimeFormatter.format(selected.getUpdatedAt()));
              persistenceHandler.updateNote(selected);
              notesListView.refresh();
            });

    contentArea
        .textProperty()
        .addListener(
            (observer, oldContent, newContent) -> {
              Note selected = notesListView.getSelectionModel().getSelectedItem();
              if (selected == null) {
                return;
              }
              selected.setContent(newContent);
              persistenceHandler.updateNote(selected);
              updatedLabel.setText("Updated: " + dateTimeFormatter.format(selected.getUpdatedAt()));
            });
  }

  /** Creates a new note and is shown in the list of notes. */
  @FXML
  private void onNewNote() {
    Note note = new Note();
    noteList.addNote(note);
    notes.add(note);
    persistenceHandler.writeNote(note);
    notesListView.getSelectionModel().select(note);
  }

  /** Deletes the selected note and removed from the list of notes. */
  @FXML
  private void onDeleteNote() {
    Note selected = notesListView.getSelectionModel().getSelectedItem();
    if (selected == null) {
      return;
    }
    noteList.removeNote(selected);
    notes.remove(selected);
    persistenceHandler.deleteNote(selected);
  }

  /**
   * This method will update the title, content and date times on the note editor.
   *
   * @param note - The note to show
   */
  private void showNote(Note note) {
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
  }
}
