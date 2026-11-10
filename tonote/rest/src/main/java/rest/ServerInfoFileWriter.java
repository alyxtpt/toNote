package rest;

import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.context.WebServerInitializedEvent;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Writes the hostname and port of the running server to a file, so the UI can discover it. The file
 * is removed again when the server shuts down.
 */
@Component
public class ServerInfoFileWriter {

  /** The directory the server info file is written to. */
  static final Path SERVER_INFO_DIR = Path.of(System.getProperty("user.home"), ".tonote");

  /** The file the server info is written to. Must match the location read by the UI. */
  static final Path SERVER_INFO_FILE = SERVER_INFO_DIR.resolve("server.properties");

  private final String hostname;

  /**
   * Creates a new ServerInfoFileWriter.
   *
   * @param hostname the hostname the server is bound to
   */
  public ServerInfoFileWriter(@Value("${server.address:localhost}") String hostname) {
    this.hostname = hostname;
  }

  /**
   * Writes the server info file once the web server has started.
   *
   * @param event the event published when the web server is initialized
   * @throws IOException if the file could not be written
   */
  @EventListener
  public void onStarted(WebServerInitializedEvent event) throws IOException {
    Properties properties = new Properties();
    properties.setProperty("hostname", hostname);
    properties.setProperty("port", String.valueOf(event.getWebServer().getPort()));

    Files.createDirectories(SERVER_INFO_DIR);
    try (Writer writer = Files.newBufferedWriter(SERVER_INFO_FILE, StandardCharsets.UTF_8)) {
      properties.store(writer, "toNote server info");
    }
  }

  /**
   * Deletes the server info file when the server shuts down.
   *
   * @param event the event published when the application context is closed
   * @throws IOException if the file could not be deleted
   */
  @EventListener
  public void onShutdown(ContextClosedEvent event) throws IOException {
    Files.deleteIfExists(SERVER_INFO_FILE);
  }
}
