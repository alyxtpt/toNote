package ui;

import javafx.scene.control.TextInputControl;
import org.junit.jupiter.api.BeforeAll;
import org.testfx.framework.junit5.ApplicationTest;

/** Common setup and helpers for the UI tests. */
public abstract class UiTest extends ApplicationTest {
  /**
   * This method will set up the application for headless mode.
   *
   * @see App#supportHeadless()
   */
  @BeforeAll
  public static void setupHeadless() {
    App.supportHeadless();
  }

  /**
   * Sets the text of a text input directly, instead of typing it character by character.
   *
   * @param query the query used to look up the text input
   * @param text the text to set
   */
  protected void setText(String query, String text) {
    TextInputControl input = lookup(query).queryTextInputControl();
    interact(() -> input.setText(text));
  }
}
