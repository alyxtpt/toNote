package ui;

import dataaccess.DirectToNoteAccess;
import dataaccess.RemoteToNoteAccess;
import dataaccess.ToNoteAccess;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javafx.application.Application;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

/** Tests for the App class. */
public class AppTest extends UiTest {
  private Stage stage;
  private ToNoteAccess previousAccess;

  @Override
  public void start(Stage stage) throws Exception {
    this.stage = stage;
    previousAccess = SuperController.toNoteAccess;

    new App(writeServerInfoFile()).start(stage);
  }

  /**
   * Writes a temporary server info file, so the app chooses remote access regardless of whether a
   * server is running on this machine.
   */
  private static Path writeServerInfoFile() throws IOException {
    Path file = Files.createTempFile("tonote-server", ".properties");
    file.toFile().deleteOnExit();
    Files.writeString(file, "hostname=localhost\nport=8080\n");
    return file;
  }

  /** Restores the access so the remote one set by the app does not leak into other tests. */
  @AfterEach
  public void restoreAccess() {
    SuperController.setToNoteAccess(previousAccess);
  }

  @Test
  public void testStartShowsStage() {
    Assertions.assertTrue(stage.isShowing());
    Assertions.assertEquals("toNote", stage.getTitle());
    Assertions.assertNotNull(stage.getScene());
  }

  @Test
  public void testStartShowsLogin() {
    Assertions.assertTrue(lookup("#formContainer").tryQuery().isPresent());
    Assertions.assertTrue(lookup("#login").tryQuery().isPresent());
  }

  @Test
  public void testStartSetsRemoteAccess() {
    Assertions.assertInstanceOf(RemoteToNoteAccess.class, SuperController.toNoteAccess);
  }

  @Test
  public void testCreateToNoteAccessWithServerInfoFile() throws Exception {
    Assertions.assertInstanceOf(
        RemoteToNoteAccess.class, App.createToNoteAccess(writeServerInfoFile()));
  }

  @Test
  public void testCreateToNoteAccessWithoutServerInfoFile() throws Exception {
    Path missing = Path.of(System.getProperty("java.io.tmpdir"), "tonote-missing.properties");
    Files.deleteIfExists(missing);

    Assertions.assertInstanceOf(DirectToNoteAccess.class, App.createToNoteAccess(missing));
  }

  @Test
  public void testAppDefaultConstructor() throws Exception {
    App app = new App();
    Assertions.assertNotNull(app);
  }

  @Test
  public void testMainLaunchesApplication() {
    String[] args = {"arg1", "arg2"};

    try (MockedStatic<Application> application = Mockito.mockStatic(Application.class)) {
      App.main(args);

      application.verify(() -> Application.launch(args));
    }
  }
}
