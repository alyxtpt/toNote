package ui;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import persistence.UserPersistenceHandler;

/** The controller class for the Main.fxml, in addition to control Login- and RegisterController. */
public class MainController {
  @FXML private StackPane formContainer;

  private UserPersistenceHandler userPersistenceHandler;

  /** Shows the login form by default. */
  @FXML
  public void initialize() {
    showLogin();
  }

  /** Sets the UserPersistenceHandler. Used for tests. */
  public void setUserPersistenceHandler(UserPersistenceHandler userPersistenceHandler) {
    this.userPersistenceHandler = userPersistenceHandler;
  }

  /** Change the view to the Login form. */
  public void showLogin() {
    loadForm("Login.fxml");
  }

  /** Change the view to the Register form. */
  public void showRegister() {
    loadForm("Register.fxml");
  }

  private void loadForm(String fxmlFile) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
      Parent form = loader.load();

      Object controller = loader.getController();
      if (controller instanceof LoginController lc) {
        lc.setMainController(this);
        if (userPersistenceHandler != null) {
          lc.setUserPersistenceHandler(userPersistenceHandler);
        }
      }
      if (controller instanceof RegisterController rc) {
        rc.setMainController(this);
        if (userPersistenceHandler != null) {
          rc.setUserPersistenceHandler(userPersistenceHandler);
        }
      }

      formContainer.getChildren().setAll(form);
    } catch (IOException e) {
      throw new IllegalStateException("Could not load " + fxmlFile, e);
    }
  }
}
