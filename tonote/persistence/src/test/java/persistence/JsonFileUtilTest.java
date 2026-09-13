package persistence;

import com.google.gson.reflect.TypeToken;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** This is a test class for JsonFileUtil. */
public class JsonFileUtilTest {
  /** A simple class to test the JsonFileUtil methods. */
  public class User {
    public String name;
    public int age;

    User(String name, int age) {
      this.name = name;
      this.age = age;
    }
  }

  private Path filePath = Path.of("test.txt");

  private User testUser = new User("test", 25);

  /** Helper method to delete test files. */
  private void deleteFile(Path filePath) {
    try {
      Files.deleteIfExists(filePath);
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void testCreateFile() {
    JsonFileUtil.createFile(filePath);
    Assertions.assertTrue(Files.exists(filePath));
    deleteFile(filePath);
  }

  @Test
  public void testWriteAndReadFile() {
    JsonFileUtil.createFile(filePath);
    JsonFileUtil.writeFile(filePath, testUser);
    User readUser = JsonFileUtil.readFile(filePath, new TypeToken<User>() {});
    Assertions.assertEquals(testUser.name, readUser.name);
    Assertions.assertEquals(testUser.age, readUser.age);
    deleteFile(filePath);
  }
}
