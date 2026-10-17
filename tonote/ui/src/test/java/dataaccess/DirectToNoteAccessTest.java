package dataaccess;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** Test class for direct note access. */
public class DirectToNoteAccessTest {
  @Test
  public void testConstructor() {
    DirectToNoteAccess access = new DirectToNoteAccess(false);
    Assertions.assertNotNull(access);
  }
}
