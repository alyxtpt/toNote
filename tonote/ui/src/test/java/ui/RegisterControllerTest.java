package ui;

import java.nio.file.Path;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import persistence.UserPersistenceHandler;

/** UI tests for {@link RegisterController}. */
public class RegisterControllerTest extends ApplicationTest {
  private MainController mainController;
  private Button registerButton;
  private Label statusLabel;
  private UserPersistenceHandler userPersistenceHandler;
  private final Path testPath = Path.of(System.getProperty("user.home"), ".tonote", "test.db");

  /**
   * This method will set up the application for headless mode.
   *
   * @see App#supportHeadless()
   */
  @BeforeAll
  public static void setupHeadless() {
    App.supportHeadless();
  }

  @Override
  public void start(Stage stage) throws Exception {
    mainController = new MainController();
    userPersistenceHandler = new UserPersistenceHandler(testPath, true);

    mainController.setUserPersistenceHandler(userPersistenceHandler);

    FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Main.fxml"));
    loader.setControllerFactory(type -> mainController);
    Parent root = loader.load();

    mainController.showRegister();

    registerButton = (Button) root.lookup("#registerButton");
    statusLabel = (Label) root.lookup("#statusLabel");

    stage.setScene(new Scene(root));
    stage.show();
  }

  @Test
  public void testRegisterButtonEnabledWhenFieldsFilled() {
    Assertions.assertTrue(registerButton.isDisabled());

    clickOn("#emailField");
    write("test@stud.ntnu.no");

    clickOn("#passwordField");
    write("password");

    clickOn("#confirmPasswordField");
    write("password");

    Assertions.assertFalse(registerButton.isDisabled());
  }

  @Test
  public void testRegisterExistingUser() {
    clickOn("#emailField");
    write("user1@stud.ntnu.no");
    clickOn("#passwordField");
    write("password1");
    clickOn("#confirmPasswordField");
    write("password1");

    clickOn("#registerButton");
    Assertions.assertEquals("This user already exists.", statusLabel.getText());
  }

  @Test
  public void testNotMatchingPasswords() {
    clickOn("#emailField");
    write("test@stud.ntnu.no");
    clickOn("#passwordField");
    write("password1");
    clickOn("#confirmPasswordField");
    write("password2");

    clickOn("#registerButton");
    Assertions.assertEquals("Passwords do not match.", statusLabel.getText());
  }

  @Test
  public void testRegisterSuccessful() {
    clickOn("#emailField");
    write("test@stud.ntnu.no");
    clickOn("#passwordField");
    write("password");
    clickOn("#confirmPasswordField");
    write("password");

    clickOn("#registerButton");

    Assertions.assertTrue(lookup("#login").tryQuery().isPresent());
  }
}
