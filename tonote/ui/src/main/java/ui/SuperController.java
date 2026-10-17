package ui;

import dataaccess.ToNoteAccess;
import java.io.IOException;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Popup;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.Window;

/** The controller class that handles changing scenes. */
public abstract class SuperController {
  static ToNoteAccess toNoteAccess;

  /**
   * Sets the ToNoteAccess instance to be used by all controllers.
   *
   * @param toNoteAccess the ToNoteAccess instance to be used
   */
  public static void setToNoteAccess(ToNoteAccess toNoteAccess) {
    SuperController.toNoteAccess = toNoteAccess;
  }

  /**
   * Changes the scene to the given FXML and configure the new controller.
   *
   * @param fxmlName the name of the FXML file
   * @param scene the scene that the element is in
   * @param <T> the controller type of the target FXML
   */
  protected void setScene(String fxmlName, Scene scene) {
    setScene(fxmlName, scene, controller -> {});
  }

  /**
   * Changes the scene and lets the caller configure the new controller before it is shown.
   *
   * @param <T> the controller type of the target FXML
   */
  protected <T> void setScene(String fxmlName, Scene scene, Consumer<T> configure) {
    try {
      FXMLLoader loader =
          new FXMLLoader(getClass().getResource(String.format("/ui/%s.fxml", fxmlName)));
      Parent root = loader.load();

      T controller = loader.getController();
      configure.accept(controller);

      Stage stage = (Stage) scene.getWindow();
      stage.setScene(new Scene(root));
      stage.show();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  /**
   * Opens a popup from the given FXML, centered on the screen the owner window is on.
   *
   * @param fxmlName the name of the FXML file
   * @param owner the window that owns the popup
   * @param configure lets the caller set up the popup's controller before it is shown
   * @param <T> the controller type of the popup FXML
   */
  protected <T> void newPopup(String fxmlName, Window owner, BiConsumer<T, Popup> configure) {
    try {
      FXMLLoader loader =
          new FXMLLoader(getClass().getResource(String.format("/ui/%s.fxml", fxmlName)));
      Parent root = loader.load();

      Popup popup = new Popup();
      popup.setAutoHide(true);
      popup.getContent().add(root);

      T controller = loader.getController();
      configure.accept(controller, popup);

      popup.setOnShown(
          e -> {
            Rectangle2D screen =
                Screen.getScreensForRectangle(
                        owner.getX(), owner.getY(), owner.getWidth(), owner.getHeight())
                    .get(0)
                    .getVisualBounds();
            popup.setX(screen.getMinX() + (screen.getWidth() - popup.getWidth()) / 2);
            popup.setY(screen.getMinY() + (screen.getHeight() - popup.getHeight()) / 2);
          });

      popup.show(owner);
    } catch (IOException e) {
      throw new IllegalStateException("Could not load popup " + fxmlName, e);
    }
  }
}
