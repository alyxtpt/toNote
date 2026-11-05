package ui;

import dataaccess.DirectToNoteAccess;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** UI tests for {@link RegisterController}. */
public class RegisterControllerTest extends UiTest {
  private MainController mainController;
  private Button registerButton;
  private Label statusLabel;
  private Hyperlink loginLink;

  @Override
  public void start(Stage stage) throws Exception {
    mainController = new MainController();

    RegisterController.setToNoteAccess(new DirectToNoteAccess(true));

    FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Main.fxml"));
    loader.setControllerFactory(type -> mainController);
    Parent root = loader.load();

    mainController.showRegister();

    registerButton = (Button) root.lookup("#registerButton");
    statusLabel = (Label) root.lookup("#statusLabel");
    loginLink = (Hyperlink) root.lookup("#toLoginLink");
    stage.setScene(new Scene(root));
    stage.show();
  }

  @Test
  public void testRegisterButtonEnabledWhenFieldsFilled() {
    Assertions.assertTrue(registerButton.isDisabled());

    setText("#emailField", "test@stud.ntnu.no");

    setText("#passwordField", "password");

    setText("#confirmPasswordField", "password");

    Assertions.assertFalse(registerButton.isDisabled());
  }

  @Test
  public void testRegisterExistingUser() {
    setText("#emailField", "user1@stud.ntnu.no");
    setText("#passwordField", "password1");
    setText("#confirmPasswordField", "password1");

    clickOn("#registerButton");
    Assertions.assertEquals("User could not be created.", statusLabel.getText());
  }

  @Test
  public void testNotMatchingPasswords() {
    setText("#emailField", "test@stud.ntnu.no");
    setText("#passwordField", "password1");
    setText("#confirmPasswordField", "password2");

    clickOn("#registerButton");
    Assertions.assertEquals("Passwords do not match.", statusLabel.getText());
  }

  @Test
  public void testRegisterSuccessful() {
    setText("#emailField", "test@stud.ntnu.no");
    setText("#passwordField", "password");
    setText("#confirmPasswordField", "password");

    clickOn("#registerButton");

    Assertions.assertTrue(lookup("#login").tryQuery().isPresent());
  }

  @Test
  public void testSwitchToLogin() {
    clickOn("#toLoginLink");

    Assertions.assertTrue(lookup("#login").tryQuery().isPresent());
  }
}
