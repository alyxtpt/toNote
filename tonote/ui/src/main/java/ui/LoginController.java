package ui;

import core.User;
import javafx.beans.binding.BooleanBinding;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import persistence.UserPersistenceHandler;

/** The controller class for the Login.fxml. */
public class LoginController extends SuperController {
  @FXML private TextField emailField;
  @FXML private PasswordField passwordField;
  @FXML private Button loginButton;
  @FXML private Label statusLabel;

  private MainController mainController;
  private UserPersistenceHandler userPersistenceHandler = new UserPersistenceHandler();

  /** Initializes the login form. */
  @FXML
  public void initialize() {
    BooleanBinding filled =
        emailField.textProperty().isNotEmpty().and(passwordField.textProperty().isNotEmpty());
    loginButton.disableProperty().bind(filled.not());
  }

  /** Sets the MainController. */
  public void setMainController(MainController mainController) {
    this.mainController = mainController;
  }

  /** Replaces the UserPersistenceHandler, used for tests. */
  public void setUserPersistenceHandler(UserPersistenceHandler userPersistenceHandler) {
    this.userPersistenceHandler = userPersistenceHandler;
  }

  @FXML
  private void onLogin() {
    User user = userPersistenceHandler.getUserByEmail(emailField.getText());
    if (user == null) {
      displayStatusLabel(false);
      return;
    }

    if (!userPersistenceHandler.login(
        emailField.getText(), passwordField.getText().toCharArray())) {
      displayStatusLabel(false);
      return;
    }

    displayStatusLabel(true);
    super.<NoteController>setScene("Note", emailField.getScene(), c -> c.setUser(user));
  }

  @FXML
  private void goToRegister() {
    mainController.showRegister();
  }

  private void displayStatusLabel(boolean empty) {
    if (empty) {
      statusLabel.setText("");
    } else {
      statusLabel.setText("Email or password is invalid.");
    }
  }
}
