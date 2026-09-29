package persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;

/** A utility class for reading and writing JSON files. */
public class JsonFileUtil {

  private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

  /**
   * This method creates a file if it does not exist.
   *
   * @param filePath the path object to the file
   */
  public static void createFile(Path filePath) {
    if (filePath == null) {
      throw new NullPointerException("filePath can not be null");
    }
    if (!Files.exists(filePath)) {
      try {
        Path parent = filePath.getParent();
        if (parent != null) {
          Files.createDirectories(parent);
        }
        Files.createFile(filePath);
      } catch (IOException e) {
        System.out.println(e.getMessage());
      }
    }
  }

  /**
   * This method writes data to a file.
   *
   * @param <T> generic object type
   * @param filePath the path object to the file
   * @param data the data to write to the file
   * @return true if the data was written successfully, false otherwise
   */
  public static <T> boolean writeFile(Path filePath, T data) {
    try (Writer writer = new FileWriter(filePath.toFile(), Charset.forName("UTF-8"))) {
      gson.toJson(data, writer);
      return true;
    } catch (IOException | JsonIOException e) {
      System.out.println("An error occurred while writing to the file");
      System.out.println(e.getMessage());
      return false;
    }
  }

  /**
   * This method reads data from a file.
   *
   * @param <T> generic object type
   * @param filePath the path object to the file
   * @param type the type object
   * @return the data read from the file
   */
  public static <T> T readFile(Path filePath, TypeToken<T> type) {
    T data = null;
    try (Reader reader = new FileReader(filePath.toFile(), Charset.forName("UTF-8"))) {
      data = gson.fromJson(reader, type);
    } catch (IOException | JsonIOException | JsonSyntaxException e) {
      System.out.println("An error occurred while reading from the file");
      System.out.println(e.getMessage());
    }
    return data;
  }
}
