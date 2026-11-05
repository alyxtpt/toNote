package ui;

import dataaccess.RemoteToNoteAccess;
import dataaccess.ToNoteAccess;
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

    new App().start(stage);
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
  public void testMainLaunchesApplication() {
    String[] args = {"arg1", "arg2"};

    try (MockedStatic<Application> application = Mockito.mockStatic(Application.class)) {
      App.main(args);

      application.verify(() -> Application.launch(args));
    }
  }
}
