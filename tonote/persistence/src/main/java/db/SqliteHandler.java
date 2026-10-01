package db;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** A class for handling Sqlite database operations. */
public abstract class SqliteHandler {
  /** An enum representing the resource files used for database schema and seed data. */
  enum ResourceFile {
    SCHEMA("schema.sql"),
    SEED("seed.sql");

    private final String fileName;

    ResourceFile(String fileName) {
      this.fileName = fileName;
    }

    @Override
    public String toString() {
      return fileName;
    }
  }

  protected Path dbPath;

  /** Creates an instance of the SqliteHandler and initializes the database schema. */
  public SqliteHandler() {
    createDataDirectoryIfNotExists();
    dbPath = Path.of(System.getProperty("user.home"), ".tonote", "tonote.db");
    initializeDatabaseSchema();
  }

  /**
   * Creates an instance of the SqliteHandler with a custom file path and initializes the database
   * schema.
   *
   * @param filePath the path to the database
   * @param seedDb whether to seed the database with initial data
   */
  public SqliteHandler(Path filePath, boolean seedDb) {
    // It is not allowed to throw exceptions in a constructor, so we handle the case where the file
    // path is null or does not end with ".db" by setting a default path.
    if (filePath == null) {
      System.out.println("Warning: filePath is null. Using default path.");
      filePath = Path.of(System.getProperty("user.home"), ".tonote", "temp.db");
    }

    if (!filePath.toString().endsWith(".db")) {
      System.out.println("Warning: file path does not end with '.db'. Using default path.");
      filePath = Path.of(System.getProperty("user.home"), ".tonote", "temp.db");
    }

    createDataDirectoryIfNotExists();
    dbPath = filePath.toAbsolutePath();
    if (seedDb) {
      resetDatabase(true);
    } else {
      initializeDatabaseSchema();
    }
  }

  /** Creates the data directory if it does not exist. */
  public static void createDataDirectoryIfNotExists() {
    Path dataDir = Path.of(System.getProperty("user.home"), ".tonote");
    if (!dataDir.toFile().exists()) {
      boolean created = dataDir.toFile().mkdirs();
      if (!created) {
        System.out.println("Warning: Could not create data directory at " + dataDir);
      }
    }
  }

  /**
   * Executes the SQL statements in the specified resource file.
   *
   * @param resourceFile the name of the resource file containing SQL statements
   */
  private void executeSqlFile(ResourceFile resourceFile) {
    try (InputStream in = getClass().getResourceAsStream("/db/" + resourceFile)) {
      if (in == null) {
        throw new IllegalStateException(resourceFile + " not found on classpath");
      }

      String sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);

      try (var conn = getConnection();
          var stmt = conn.createStatement()) {
        for (String s : sql.split(";")) {
          if (!s.isBlank()) {
            stmt.execute(s);
          }
        }
      } catch (SQLException e) {
        System.out.println(e.getMessage());
      }
    } catch (Exception e) {
      System.out.println(
          "An error occurred while reading the " + resourceFile + " file: " + e.getMessage());
    }
  }

  /** Initializes the database schema. */
  private void initializeDatabaseSchema() {
    executeSqlFile(ResourceFile.SCHEMA);
  }

  /** Returns a connection to the database. */
  protected Connection getConnection() {
    try {
      return DriverManager.getConnection(String.format("jdbc:sqlite:%s", dbPath.toAbsolutePath()));
    } catch (SQLException e) {
      System.out.println("An error occurred while connecting to the database: " + e.getMessage());
      return null;
    }
  }

  /** Resets the database by deleting the database file and reinitializing the schema. */
  public void resetDatabase(boolean seedDb) {
    try (var conn = getConnection();
        var stmt = conn.createStatement()) {
      stmt.execute("DROP TABLE IF EXISTS notes");
      stmt.execute("DROP TABLE IF EXISTS users");
      stmt.execute("DROP TABLE IF EXISTS pins");
    } catch (SQLException e) {
      System.out.println("An error occurred while resetting the database: " + e.getMessage());
      return;
    }

    initializeDatabaseSchema();
    if (seedDb) {
      executeSqlFile(ResourceFile.SEED);
    }
  }
}
