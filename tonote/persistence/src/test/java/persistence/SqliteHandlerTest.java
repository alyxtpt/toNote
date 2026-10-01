package persistence;

import java.nio.file.Path;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** We use the UserPersistenceHandler to test the SqliteHandler abstract class. */
public class SqliteHandlerTest {
  @Test
  public void testConstructor() {
    UserPersistenceHandler sqliteHandler = new UserPersistenceHandler();
    Assertions.assertNotNull(sqliteHandler);
  }

  @Test
  public void testConstructorWithInvalidParameters() {
    Assertions.assertNotNull(new UserPersistenceHandler(null, false));
    Assertions.assertNotNull(new UserPersistenceHandler(Path.of("test.json"), false));
  }
}
