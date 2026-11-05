package ui;

import core.Note;
import core.User;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.shape.SVGPath;
import javafx.stage.Popup;
import ui.SortFilterPopupController.DateFilter;
import ui.SortFilterPopupController.SortOption;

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
  @FXML private TextField searchBar;
  @FXML private Button sortFilterNotesButton;
  @FXML private SVGPath pinIcon;

  private static final String PIN_ICON =
      "M12 17v5 M9 10.76a2 2 0 0 1-1.11 1.79l-1.78.9A2 2 0 0 0 5 15.24V16a1 1 0 0 0 1 1h12a1 1 0 0"
          + " 0 1-1v-.76a2 2 0 0 0-1.11-1.79l-1.78-.9A2 2 0 0 1 15 10.76V7a1 1 0 0 1 1-1 2 2 0 0 0"
          + " 0-4H8a2 2 0 0 0 0 4 1 1 0 0 1 1 1z";

  private static final String UNPIN_ICON =
      "M12 17v5 M15 9.34V7a1 1 0 0 1 1-1 2 2 0 0 0 0-4H7.89 M2 2l20 20 M9 9v1.76a2 2 0 0 1-1.11"
          + " 1.79l-1.78.9A2 2 0 0 0 5 15.24V16a1 1 0 0 0 1 1h11";

  // These two lists are the source of truth and only modified.
  private ObservableList<Note> notes = FXCollections.observableArrayList();
  private ObservableList<Note> pinnedNotes = FXCollections.observableArrayList();

  // Filtered -> Sorted -> ListView
  private FilteredList<Note> filteredNotes;
  private FilteredList<Note> filteredPinnedNotes;
  private SortedList<Note> sortedNotes;
  private SortedList<Note> sortedPinnedNotes;

  private User user;
  private boolean updatingEditor = false;

  private SortOption currentSort = SortOption.LAST_UPDATED;
  private DateFilter dateFilter = DateFilter.EMPTY;
  private boolean ascending = true;

  private DateTimeFormatter dateTimeFormatter =
      DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm", Locale.ENGLISH)
          .withZone(ZoneId.systemDefault());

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
                onNewNote();
                selected = getSelectedNote();
              }
              selected.setTitle(newTitle);
              updatedLabel.setText("Updated: " + dateTimeFormatter.format(selected.getUpdatedAt()));
              NoteController.toNoteAccess.updateNote(selected);
              notesListView.refresh();
              pinnedNotesListView.refresh();
              applySort();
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
                onNewNote();
                selected = getSelectedNote();
              }
              selected.setContent(newContent);
              updatedLabel.setText("Updated: " + dateTimeFormatter.format(selected.getUpdatedAt()));
              NoteController.toNoteAccess.updateNote(selected);
              notesListView.refresh();
              pinnedNotesListView.refresh();
              applySort();
            });

    searchBar.textProperty().addListener((observer, oldSearch, newSearch) -> applyFilter());

    updatePinButton(null);
  }

  /** Creates a new note and is shown in the list of notes. */
  @FXML
  private void onNewNote() {
    Note note = new Note(user.getId());
    user.addNote(note);
    notes.add(note);
    NoteController.toNoteAccess.addNote(note);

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
      NoteController.toNoteAccess.removePin(selected.getId(), user.getId());
    } else {
      notes.remove(selected);
    }

    NoteController.toNoteAccess.deleteNote(selected);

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
      NoteController.toNoteAccess.removePin(selected.getId(), user.getId());

      pinnedNotesListView.getSelectionModel().clearSelection();
      notesListView.getSelectionModel().select(selected);
    } else {
      user.addPinnedNote(selected);
      notes.remove(selected);
      pinnedNotes.add(selected);
      NoteController.toNoteAccess.addPin(selected.getId(), user.getId());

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

  /** Creates a popup window to choose how the notes are sorted and filtered. */
  @FXML
  private void onSortFilterNotes() {
    super.newPopup(
        "SortFilterPopup",
        sortFilterNotesButton.getScene().getWindow(),
        (SortFilterPopupController controller, Popup popup) -> {
          controller.setSort(currentSort, ascending);
          controller.setFilter(dateFilter);
          controller.setOnSortChange(
              (option, asc) -> {
                currentSort = option;
                ascending = asc;
                applySort();
              });
          controller.setOnFilterChange(
              filter -> {
                dateFilter = filter;
                applyFilter();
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
    pinIcon.setContent(isPinned(note) ? UNPIN_ICON : PIN_ICON);
    pinNoteButton.getTooltip().setText(isPinned(note) ? "Unpin note" : "Pin note");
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
   * A helper method to check if the dates are within the limits.
   *
   * @param date the date to check
   * @param after the earliest allowed date, or {@code null} for no limit
   * @param before the latest allowed date, or {@code null} for no limit
   * @return {@code true} if the date is within the limits
   */
  private static boolean withinDates(LocalDate date, LocalDate after, LocalDate before) {
    return (after == null || !date.isBefore(after)) && (before == null || !date.isAfter(before));
  }

  /** Filters notes and pinned notes by the search and the date limits. */
  private void applyFilter() {
    List<String> words = List.of(searchBar.getText().toLowerCase().split(" "));

    Predicate<Note> matches =
        note -> {
          for (String word : words) {
            if (!note.getTitle().trim().toLowerCase().contains(word)
                && !note.getContent().toLowerCase().contains(word)) {
              return false;
            }
          }

          LocalDate created = note.getCreatedAt().atZone(ZoneId.systemDefault()).toLocalDate();
          LocalDate updated = note.getUpdatedAt().atZone(ZoneId.systemDefault()).toLocalDate();
          return withinDates(created, dateFilter.createdAfter(), dateFilter.createdBefore())
              && withinDates(updated, dateFilter.updatedAfter(), dateFilter.updatedBefore());
        };

    filteredNotes.setPredicate(matches);
    filteredPinnedNotes.setPredicate(matches);
  }

  /** Sort the notes after selected sorting option. */
  private void applySort() {
    Comparator<Note> comparator =
        switch (currentSort) {
          case ALPHABETICAL ->
              Comparator.comparing((Note note) -> note.getTitle(), String.CASE_INSENSITIVE_ORDER)
                  .thenComparing(Note::getCreatedAt);
          case CREATED_AT -> Comparator.comparing(Note::getCreatedAt).reversed();
          case LAST_UPDATED ->
              Comparator.comparing(Note::getUpdatedAt).reversed().thenComparing(Note::getCreatedAt);
        };
    if (!ascending) {
      comparator = comparator.reversed();
    }

    sortedNotes.setComparator(null);
    sortedPinnedNotes.setComparator(null);
    sortedNotes.setComparator(comparator);
    sortedPinnedNotes.setComparator(comparator);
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

    filteredNotes = new FilteredList<>(notes, note -> true);
    filteredPinnedNotes = new FilteredList<>(pinnedNotes, note -> true);

    sortedNotes = new SortedList<>(filteredNotes);
    sortedPinnedNotes = new SortedList<>(filteredPinnedNotes);

    notesListView.setItems(sortedNotes);
    pinnedNotesListView.setItems(sortedPinnedNotes);

    applyFilter();
    applySort();
  }
}
