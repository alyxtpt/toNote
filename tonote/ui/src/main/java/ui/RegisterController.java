package ui;

import javafx.beans.binding.BooleanBinding;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/** The controller class for the Register.fxml. */
public class RegisterController extends SuperController {

  @FXML private TextField emailField;
  @FXML private PasswordField passwordField;
  @FXML private PasswordField confirmPasswordField;
  @FXML private Button registerButton;
  @FXML private Label statusLabel;

  private MainController mainController;

  /** Initializes the register form. */
  @FXML
  public void initialize() {
    BooleanBinding filled =
        emailField
            .textProperty()
            .isNotEmpty()
            .and(passwordField.textProperty().isNotEmpty())
            .and(confirmPasswordField.textProperty().isNotEmpty());
    registerButton.disableProperty().bind(filled.not());
  }

  /** Sets the MainController. */
  public void setMainController(MainController mainController) {
    this.mainController = mainController;
  }

  @FXML
  private void onRegister() {
    if (!passwordField.getText().equals(confirmPasswordField.getText())) {
      setStatusLabel("Passwords do not match.");
      return;
    }

    boolean registerUser =
        RegisterController.toNoteAccess.register(
            emailField.getText(), passwordField.getText().toCharArray());

    if (!registerUser) {
      setStatusLabel("User could not be created.");
      return;
    }

    setStatusLabel("");
    super.setScene("Main", emailField.getScene());
  }

  @FXML
  private void goToLogin() {
    mainController.showLogin();
  }

  private void setStatusLabel(String status) {
    statusLabel.setText(status);
  }
}
