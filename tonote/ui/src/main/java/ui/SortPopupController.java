package ui;

import java.util.function.BiConsumer;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;

/** The controller class for the SortPopup.fxml view. */
public class SortPopupController {
  @FXML private ToggleGroup sortGroup;
  @FXML private RadioButton alphabeticalRadio;
  @FXML private RadioButton createdAtRadio;
  @FXML private RadioButton lastUpdatedRadio;

  @FXML private ToggleGroup orderGroup;
  @FXML private RadioButton ascendingRadio;
  @FXML private RadioButton descendingRadio;

  /** Enums for the sorting options. */
  public enum SortOption {
    ALPHABETICAL,
    CREATED_AT,
    LAST_UPDATED
  }

  private BiConsumer<SortOption, Boolean> onSortChange;

  /** Initializes the sort popup window. */
  @FXML
  private void initialize() {
    alphabeticalRadio.setUserData(SortOption.ALPHABETICAL);
    createdAtRadio.setUserData(SortOption.CREATED_AT);
    lastUpdatedRadio.setUserData(SortOption.LAST_UPDATED);

    sortGroup
        .selectedToggleProperty()
        .addListener((observer, oldToggle, newToggle) -> notifyChange());
    orderGroup
        .selectedToggleProperty()
        .addListener((observer, oldToggle, newToggle) -> notifyChange());
  }

  /** Reports the current sort option and order. */
  private void notifyChange() {
    if (onSortChange == null
        || sortGroup.getSelectedToggle() == null
        || orderGroup.getSelectedToggle() == null) {
      return;
    }
    SortOption option = (SortOption) sortGroup.getSelectedToggle().getUserData();
    onSortChange.accept(option, ascendingRadio.isSelected());
  }

  /**
   * Show the options visually in the view.
   *
   * @param option The sort option
   * @param ascending {@code true} for ascending order, {@code false} for descending
   */
  public void setSort(SortOption option, boolean ascending) {
    switch (option) {
      case ALPHABETICAL:
        alphabeticalRadio.setSelected(true);
        break;
      case CREATED_AT:
        createdAtRadio.setSelected(true);
        break;
      case LAST_UPDATED:
        lastUpdatedRadio.setSelected(true);
        break;
      default:
        lastUpdatedRadio.setSelected(true);
    }
    (ascending ? ascendingRadio : descendingRadio).setSelected(true);
  }

  /**
   * The action that the popup runs whenever the user changes the sorting option.
   *
   * @param onSortChange The consumer that will be run.
   */
  public void setOnSortChange(BiConsumer<SortOption, Boolean> onSortChange) {
    this.onSortChange = onSortChange;
  }
}
