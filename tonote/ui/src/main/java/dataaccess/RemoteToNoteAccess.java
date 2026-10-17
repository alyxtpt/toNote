package dataaccess;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import core.Note;
import core.User;
import dtos.PinRequest;
import dtos.UserAuthRequest;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/** Implementation of ToNoteAccess that communicates with a remote REST API. */
public class RemoteToNoteAccess implements ToNoteAccess {
  private final URI endpointBaseUri;

  private static final String APPLICATION_JSON = "application/json";

  private static final String ACCEPT_HEADER = "Accept";

  private static final String CONTENT_TYPE_HEADER = "Content-Type";

  private Gson gson;

  private final HttpClient httpClient;

  /** Constructs a new RemoteToNoteAccess with the given endpoint base URI. */
  public RemoteToNoteAccess(URI endpointBaseUri) {
    this(endpointBaseUri, HttpClient.newHttpClient());
  }

  /**
   * Constructs a new RemoteToNoteAccess with the given endpoint base URI and HTTP client for
   * testing.
   */
  RemoteToNoteAccess(URI endpointBaseUri, HttpClient httpClient) {
    this.endpointBaseUri = endpointBaseUri;
    this.httpClient = httpClient;
    this.gson = new GsonBuilder().setPrettyPrinting().create();
  }

  @Override
  public User login(String email, char[] password) {
    try {
      UserAuthRequest request = new UserAuthRequest(email, password);
      String requestBody = gson.toJson(request);

      HttpRequest httpRequest =
          HttpRequest.newBuilder()
              .uri(endpointBaseUri.resolve("login"))
              .header(ACCEPT_HEADER, APPLICATION_JSON)
              .header(CONTENT_TYPE_HEADER, APPLICATION_JSON)
              .POST(HttpRequest.BodyPublishers.ofString(requestBody))
              .build();

      HttpResponse<String> response =
          httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

      if (response.statusCode() == 200) {
        return gson.fromJson(response.body(), User.class);
      } else {
        return null;
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  @Override
  public boolean register(String email, char[] password) {
    try {
      UserAuthRequest request = new UserAuthRequest(email, password);
      String requestBody = gson.toJson(request);

      HttpRequest httpRequest =
          HttpRequest.newBuilder()
              .uri(endpointBaseUri.resolve("register"))
              .header(ACCEPT_HEADER, APPLICATION_JSON)
              .header(CONTENT_TYPE_HEADER, APPLICATION_JSON)
              .POST(HttpRequest.BodyPublishers.ofString(requestBody))
              .build();

      HttpResponse<String> response =
          httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

      if (response.statusCode() == 200) {
        return Boolean.parseBoolean(response.body());
      } else {
        return false;
      }
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public int addNote(Note note) {
    try {
      String requestBody = gson.toJson(note);

      HttpRequest httpRequest =
          HttpRequest.newBuilder()
              .uri(endpointBaseUri.resolve("notes"))
              .header(ACCEPT_HEADER, APPLICATION_JSON)
              .header(CONTENT_TYPE_HEADER, APPLICATION_JSON)
              .POST(HttpRequest.BodyPublishers.ofString(requestBody))
              .build();

      HttpResponse<String> response =
          httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

      if (response.statusCode() == 200) {
        int noteId = Integer.parseInt(response.body());
        note.setId(noteId);
        return noteId;
      } else {
        return -1;
      }
    } catch (Exception e) {
      e.printStackTrace();
      return -1;
    }
  }

  @Override
  public boolean updateNote(Note note) {
    try {
      String requestBody = gson.toJson(note);

      HttpRequest httpRequest =
          HttpRequest.newBuilder()
              .uri(endpointBaseUri.resolve("notes"))
              .header(ACCEPT_HEADER, APPLICATION_JSON)
              .header(CONTENT_TYPE_HEADER, APPLICATION_JSON)
              .PUT(HttpRequest.BodyPublishers.ofString(requestBody))
              .build();

      HttpResponse<String> response =
          httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

      if (response.statusCode() == 200) {
        return Boolean.parseBoolean(response.body());
      } else {
        return false;
      }
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public boolean deleteNote(Note note) {
    try {
      String requestBody = gson.toJson(note);

      HttpRequest httpRequest =
          HttpRequest.newBuilder()
              .uri(endpointBaseUri.resolve("notes"))
              .header(ACCEPT_HEADER, APPLICATION_JSON)
              .header(CONTENT_TYPE_HEADER, APPLICATION_JSON)
              .method("DELETE", HttpRequest.BodyPublishers.ofString(requestBody))
              .build();

      HttpResponse<String> response =
          httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

      if (response.statusCode() == 200) {
        return Boolean.parseBoolean(response.body());
      } else {
        return false;
      }
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public boolean addPin(int noteId, int userId) {
    try {
      String requestBody = gson.toJson(new PinRequest(noteId, userId));

      HttpRequest httpRequest =
          HttpRequest.newBuilder()
              .uri(endpointBaseUri.resolve("pins"))
              .header(ACCEPT_HEADER, APPLICATION_JSON)
              .header(CONTENT_TYPE_HEADER, APPLICATION_JSON)
              .POST(HttpRequest.BodyPublishers.ofString(requestBody))
              .build();

      HttpResponse<String> response =
          httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

      if (response.statusCode() == 200) {
        return Boolean.parseBoolean(response.body());
      } else {
        return false;
      }
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public boolean removePin(int noteId, int userId) {
    try {
      String requestBody = gson.toJson(new PinRequest(noteId, userId));

      HttpRequest httpRequest =
          HttpRequest.newBuilder()
              .uri(endpointBaseUri.resolve("pins"))
              .header(ACCEPT_HEADER, APPLICATION_JSON)
              .header(CONTENT_TYPE_HEADER, APPLICATION_JSON)
              .method("DELETE", HttpRequest.BodyPublishers.ofString(requestBody))
              .build();

      HttpResponse<String> response =
          httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

      if (response.statusCode() == 200) {
        return Boolean.parseBoolean(response.body());
      } else {
        return false;
      }
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }
}
