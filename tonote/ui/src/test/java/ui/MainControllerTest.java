package ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** UI tests for {@link MainController}. */
public class MainControllerTest extends UiTest {
  private MainController controller;
  private StackPane formContainer;

  @Override
  public void start(Stage stage) throws Exception {
    controller = new MainController();

    FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Main.fxml"));
    loader.setControllerFactory(type -> controller);
    Parent root = loader.load();

    formContainer = (StackPane) root.lookup("#formContainer");

    stage.setScene(new Scene(root));
    stage.show();
  }

  @Test
  public void testShowLoginOnDefault() {
    Assertions.assertEquals(1, formContainer.getChildren().size());
    Assertions.assertNotNull(formContainer.lookup("#login"));
  }

  @Test
  public void testGoToRegister() {
    interact(() -> controller.showRegister());

    Assertions.assertEquals(1, formContainer.getChildren().size());
    Assertions.assertNull(formContainer.lookup("#login"));
    Assertions.assertNotNull(formContainer.lookup("#register"));
  }

  @Test
  public void testGoToLoginAfterRegister() {
    interact(() -> controller.showRegister());
    Assertions.assertNull(formContainer.lookup("#login"));
    Assertions.assertNotNull(formContainer.lookup("#register"));

    interact(() -> controller.showLogin());
    Assertions.assertEquals(1, formContainer.getChildren().size());
    Assertions.assertNotNull(formContainer.lookup("#login"));
    Assertions.assertNull(formContainer.lookup("#register"));
  }
}
