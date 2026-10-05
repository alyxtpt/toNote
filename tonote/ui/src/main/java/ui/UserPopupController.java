package ui;

import core.User;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

/** The controller class for the UserPopup.fxml view. */
public class UserPopupController {
  @FXML private Label emailLabel;
  @FXML private Label createdAtLabel;
  @FXML private Button logOutButton;

  private Runnable logOutRunner;

  private final DateTimeFormatter dateFormatter =
      DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH).withZone(ZoneId.systemDefault());

  /**
   * Fills the popup with the given user's information.
   *
   * @param user the logged in user
   */
  public void setUser(User user) {
    emailLabel.setText("Email: " + user.getEmail());
    createdAtLabel.setText("Created at: " + dateFormatter.format(user.getCreatedAt()));
  }

  /**
   * Sets the action to run when the log out button is clicked.
   *
   * @param logOutRunner the action to run on log out
   */
  public void setOnLogout(Runnable logOutRunner) {
    this.logOutRunner = logOutRunner;
  }

  /** Runs the log out action, if one has been set. */
  @FXML
  private void onLogout() {
    if (logOutRunner != null) {
      logOutRunner.run();
    }
  }
}
