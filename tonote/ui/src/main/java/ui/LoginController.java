package ui;

import core.User;
import javafx.beans.binding.BooleanBinding;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/** The controller class for the Login.fxml. */
public class LoginController extends SuperController {
  @FXML private TextField emailField;
  @FXML private PasswordField passwordField;
  @FXML private Button loginButton;
  @FXML private Label statusLabel;

  private MainController mainController;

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

  @FXML
  private void onLogin() {
    User user =
        LoginController.toNoteAccess.login(
            emailField.getText(), passwordField.getText().toCharArray());
    if (user == null) {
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
