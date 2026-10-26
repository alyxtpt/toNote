package ui;

import java.time.LocalDate;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;

/** The controller class for the SortFilterPopup.fxml view. */
public class SortFilterPopupController {
  @FXML private ToggleGroup sortGroup;
  @FXML private RadioButton alphabeticalRadio;
  @FXML private RadioButton createdAtRadio;
  @FXML private RadioButton lastUpdatedRadio;

  @FXML private ToggleGroup orderGroup;
  @FXML private RadioButton ascendingRadio;
  @FXML private RadioButton descendingRadio;

  @FXML private DatePicker createdBefore;
  @FXML private DatePicker createdAfter;
  @FXML private DatePicker lastUpdatedBefore;
  @FXML private DatePicker lastUpdatedAfter;

  /** Enums for the sorting options. */
  public enum SortOption {
    ALPHABETICAL,
    CREATED_AT,
    LAST_UPDATED
  }

  /**
   * The date limits for filtering notes. A {@code null} date means no limit.
   *
   * @param createdBefore notes must be created on or before this date
   * @param createdAfter notes must be created on or after this date
   * @param updatedBefore notes must be last updated on or before this date
   * @param updatedAfter notes must be last updated on or after this date
   */
  public record DateFilter(
      LocalDate createdBefore,
      LocalDate createdAfter,
      LocalDate updatedBefore,
      LocalDate updatedAfter) {

    /** A filter without any limits. */
    public static final DateFilter EMPTY = new DateFilter(null, null, null, null);
  }

  private BiConsumer<SortOption, Boolean> onSortChange;
  private Consumer<DateFilter> onFilterChange;

  /**
   * Keeps a pair of pickers from forming an impossible range. If a newly picked date would put
   * "after" later than "before", the other limit is cleared.
   *
   * @param before the picker for the latest allowed date
   * @param after the picker for the earliest allowed date
   */
  private void keepRangeValid(DatePicker before, DatePicker after) {
    after
        .valueProperty()
        .addListener(
            (observer, oldDate, newDate) -> {
              if (newDate != null
                  && before.getValue() != null
                  && newDate.isAfter(before.getValue())) {
                before.setValue(null);
              }
            });
    before
        .valueProperty()
        .addListener(
            (observer, oldDate, newDate) -> {
              if (newDate != null
                  && after.getValue() != null
                  && newDate.isBefore(after.getValue())) {
                after.setValue(null);
              }
            });
  }

  /** Initializes the sort popup window. */
  @FXML
  private void initialize() {
    alphabeticalRadio.setUserData(SortOption.ALPHABETICAL);
    createdAtRadio.setUserData(SortOption.CREATED_AT);
    lastUpdatedRadio.setUserData(SortOption.LAST_UPDATED);

    sortGroup
        .selectedToggleProperty()
        .addListener((observer, oldToggle, newToggle) -> notifySortChange());
    orderGroup
        .selectedToggleProperty()
        .addListener((observer, oldToggle, newToggle) -> notifySortChange());

    keepRangeValid(createdBefore, createdAfter);
    keepRangeValid(lastUpdatedBefore, lastUpdatedAfter);

    for (DatePicker picker :
        new DatePicker[] {createdBefore, createdAfter, lastUpdatedBefore, lastUpdatedAfter}) {
      picker.valueProperty().addListener((observer, oldDate, newDate) -> notifyFilterChange());
    }
  }

  @FXML
  private void onClearDates() {
    createdBefore.setValue(null);
    createdAfter.setValue(null);
    lastUpdatedBefore.setValue(null);
    lastUpdatedAfter.setValue(null);
  }

  /** Reports the current sort option and order. */
  private void notifySortChange() {
    if (onSortChange == null
        || sortGroup.getSelectedToggle() == null
        || orderGroup.getSelectedToggle() == null) {
      return;
    }
    SortOption option = (SortOption) sortGroup.getSelectedToggle().getUserData();
    onSortChange.accept(option, ascendingRadio.isSelected());
  }

  /** Reports the current date limits. */
  private void notifyFilterChange() {
    if (onFilterChange == null) {
      return;
    }
    onFilterChange.accept(
        new DateFilter(
            createdBefore.getValue(),
            createdAfter.getValue(),
            lastUpdatedBefore.getValue(),
            lastUpdatedAfter.getValue()));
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
   * Show the currently active date limits in the view.
   *
   * @param filter the active date limits
   */
  public void setFilter(DateFilter filter) {
    createdAfter.setValue(filter.createdAfter());
    createdBefore.setValue(filter.createdBefore());
    lastUpdatedAfter.setValue(filter.updatedAfter());
    lastUpdatedBefore.setValue(filter.updatedBefore());
  }

  /**
   * The action that the popup runs whenever the user changes the sorting option.
   *
   * @param onSortChange The consumer that will be run.
   */
  public void setOnSortChange(BiConsumer<SortOption, Boolean> onSortChange) {
    this.onSortChange = onSortChange;
  }

  /**
   * The action that the popup runs whenever the user changes a date.
   *
   * @param onFilterChange receives the new date limits
   */
  public void setOnFilterChange(Consumer<DateFilter> onFilterChange) {
    this.onFilterChange = onFilterChange;
  }
}
