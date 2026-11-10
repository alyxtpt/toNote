package ui;

import dataaccess.DirectToNoteAccess;
import dataaccess.RemoteToNoteAccess;
import dataaccess.ToNoteAccess;
import java.io.IOException;
import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** The main application class. */
public class App extends Application {

  static final Path SERVER_INFO_FILE =
      Path.of(System.getProperty("user.home"), ".tonote", "server.properties");

  private final Path serverInfoFile;

  /** Creates the application, reading server info from the default location. */
  public App() {
    this(SERVER_INFO_FILE);
  }

  /**
   * Creates the application, reading server info from the given file.
   *
   * @param serverInfoFile the server info file
   */
  App(Path serverInfoFile) {
    this.serverInfoFile = serverInfoFile;
  }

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

  /**
   * Creates the ToNoteAccess to use. If the server info file exists, a RemoteToNoteAccess pointing
   * at the server described in it is returned. Otherwise, a DirectToNoteAccess is returned.
   *
   * @param serverInfoFile the server info file
   * @return the ToNoteAccess to use
   * @throws IOException if the server info file exists but could not be read
   * @throws URISyntaxException if the server info file does not describe a valid URI
   */
  static ToNoteAccess createToNoteAccess(Path serverInfoFile)
      throws IOException, URISyntaxException {
    if (!Files.exists(serverInfoFile)) {
      return new DirectToNoteAccess(false);
    }

    Properties properties = new Properties();
    try (Reader reader = Files.newBufferedReader(serverInfoFile, StandardCharsets.UTF_8)) {
      properties.load(reader);
    }
    String hostname = properties.getProperty("hostname", "localhost");
    int port = Integer.parseInt(properties.getProperty("port"));

    return new RemoteToNoteAccess(new URI("http", null, hostname, port, "/tonote/", null, null));
  }

  @Override
  public void start(Stage stage) throws Exception {
    Parent root = FXMLLoader.load(getClass().getResource("/ui/Main.fxml"));

    stage.setScene(new Scene(root));
    stage.setTitle("toNote");

    SuperController.setToNoteAccess(App.createToNoteAccess(serverInfoFile));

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
