package ui;

import dataaccess.DirectToNoteAccess;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** UI tests for {@link LoginController}. */
public class LoginControllerTest extends UiTest {
  private MainController mainController;
  private TextField emailField;
  private Button loginButton;
  private Label statusLabel;
  private Hyperlink registerLink;

  @Override
  public void start(Stage stage) throws Exception {
    mainController = new MainController();

    LoginController.setToNoteAccess(new DirectToNoteAccess(true));

    FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Main.fxml"));
    loader.setControllerFactory(type -> mainController);
    Parent root = loader.load();

    emailField = (TextField) root.lookup("#emailField");
    loginButton = (Button) root.lookup("#loginButton");
    statusLabel = (Label) root.lookup("#statusLabel");
    registerLink = (Hyperlink) root.lookup("#toRegisterLink");

    stage.setScene(new Scene(root));
    stage.show();
  }

  @Test
  public void testLoginButtonEnabledWhenFieldsFilled() {
    Assertions.assertTrue(loginButton.isDisabled());

    setText("#emailField", "user1@stud.ntnu.no");

    Assertions.assertTrue(loginButton.isDisabled());

    interact(() -> emailField.clear());
    setText("#passwordField", "password1");

    Assertions.assertTrue(loginButton.isDisabled());

    setText("#emailField", "user1@stud.ntnu.no");

    Assertions.assertFalse(loginButton.isDisabled());
  }

  @Test
  public void testLoginUnknownUser() {
    setText("#emailField", "no-user@stud.ntnu.no");
    setText("#passwordField", "password");

    clickOn("#loginButton");

    Assertions.assertEquals("Email or password is invalid.", statusLabel.getText());
  }

  @Test
  public void testLoginWrongPassword() {
    setText("#emailField", "user1@stud.ntnu.no");
    setText("#passwordField", "password");

    clickOn("#loginButton");

    Assertions.assertEquals("Email or password is invalid.", statusLabel.getText());
  }

  @Test
  public void testLoginSuccessful() {
    setText("#emailField", "user1@stud.ntnu.no");
    setText("#passwordField", "password1");

    clickOn("#loginButton");

    Assertions.assertTrue(lookup("#newNoteButton").tryQuery().isPresent());
    Assertions.assertTrue(lookup("#loginButton").tryQuery().isEmpty());
  }

  @Test
  public void testSwitchToRegister() {
    clickOn("#toRegisterLink");

    Assertions.assertTrue(lookup("#register").tryQuery().isPresent());
  }
}
