package ui;

import dataaccess.RemoteToNoteAccess;
import java.net.URI;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** The main application class. */
public class App extends Application {

  /** Enables headless rendering for tests needing to run in headless mode. */
  public static void supportHeadless() {
    if (Boolean.getBoolean("headless")) {
      System.setProperty("testfx.robot", "glass");
      System.setProperty("testfx.headless", "true");
      System.setProperty("prism.order", "sw");
      System.setProperty("prism.text", "t2k");
      System.setProperty("java.awt.headless", "true");
    }
  }

  @Override
  public void start(Stage stage) throws Exception {
    Parent root = FXMLLoader.load(getClass().getResource("/ui/Main.fxml"));

    stage.setScene(new Scene(root));
    stage.setTitle("toNote");

    SuperController.setToNoteAccess(
        new RemoteToNoteAccess(new URI("http://localhost:8080/tonote/")));

    stage.show();
  }

  /**
   * The main method.
   *
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    launch(args);
  }
}
