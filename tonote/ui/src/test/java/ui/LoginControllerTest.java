package ui;

import java.nio.file.Path;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import persistence.UserPersistenceHandler;

/** UI tests for {@link LoginController}. */
public class LoginControllerTest extends ApplicationTest {
  private MainController mainController;
  private TextField emailField;
  private Button loginButton;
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

    emailField = (TextField) root.lookup("#emailField");
    loginButton = (Button) root.lookup("#loginButton");
    statusLabel = (Label) root.lookup("#statusLabel");

    stage.setScene(new Scene(root));
    stage.show();
  }

  @Test
  public void testLoginButtonEnabledWhenFieldsFilled() {
    Assertions.assertTrue(loginButton.isDisabled());

    clickOn("#emailField");
    write("user1@stud.ntnu.no");

    Assertions.assertTrue(loginButton.isDisabled());

    interact(() -> emailField.clear());
    clickOn("#passwordField");
    write("password1");

    Assertions.assertTrue(loginButton.isDisabled());

    clickOn("#emailField");
    write("user1@stud.ntnu.no");

    Assertions.assertFalse(loginButton.isDisabled());
  }

  @Test
  public void testLoginUnknownUser() {
    clickOn("#emailField");
    write("no-user@stud.ntnu.no");
    clickOn("#passwordField");
    write("password");

    clickOn("#loginButton");

    Assertions.assertEquals("Email or password is invalid.", statusLabel.getText());
  }

  @Test
  public void testLoginWrongPassword() {
    clickOn("#emailField");
    write("user1@stud.ntnu.no");
    clickOn("#passwordField");
    write("password");

    clickOn("#loginButton");

    Assertions.assertEquals("Email or password is invalid.", statusLabel.getText());
  }

  @Test
  public void testLoginSuccessful() {
    clickOn("#emailField");
    write("user1@stud.ntnu.no");
    clickOn("#passwordField");
    write("password1");

    clickOn("#loginButton");

    Assertions.assertTrue(lookup("#newNoteButton").tryQuery().isPresent());
    Assertions.assertTrue(lookup("#loginButton").tryQuery().isEmpty());
  }
}
