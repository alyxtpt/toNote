package dataaccess;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

import core.Note;
import core.User;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.time.Instant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** Tests for the {@link RemoteToNoteAccess} class. */
@ExtendWith(MockitoExtension.class)
class RemoteToNoteAccessTest {

  @Mock HttpClient httpClient;
  @Mock HttpResponse<String> response;

  RemoteToNoteAccess access;

  @BeforeEach
  public void setUp() {
    access = new RemoteToNoteAccess(URI.create("http://test/"), httpClient);
  }

  @Test
  public void testConstructor() {
    RemoteToNoteAccess access = new RemoteToNoteAccess(URI.create("http://localhost:8080/tonote"));
    Assertions.assertNotNull(access);
  }

  @Test
  public void testLoginEndpoint() throws Exception {
    when(response.statusCode()).thenReturn(200);
    when(response.body())
        .thenReturn(
"""
{
  "id": 1,
  "email": "user1@stud.ntnu.no",
  "passwordHash": "$31$16$JYH3YkG91EKqyOT1c9QTUWPz1v43CCMXIZjfzi24gXA",
  "createdAt": {
    "seconds": 1767261600,
    "nanos": 0
  },
  "noteList": {
    "notes": [
      {
        "id": 1,
        "title": "Note 1",
        "content": "Content of note 1",
        "createdAt": {
          "seconds": 1767265200,
          "nanos": 0
        },
        "updatedAt": {
          "seconds": 1767265200,
          "nanos": 0
        },
        "authorId": 1
      },
      {
        "id": 2,
        "title": "Note 2",
        "content": "Content of note 2",
        "createdAt": {
          "seconds": 1767355200,
          "nanos": 0
        },
        "updatedAt": {
          "seconds": 1767355200,
          "nanos": 0
        },
        "authorId": 1
      }
    ]
  },
  "pinnedIds": [
    1
  ],
  "passwordAuthentication": {
    "cost": 16
  }
}
""");

    doReturn(response).when(httpClient).send(any(), any());

    User user = access.login("user1@stud.ntnu.no", "password1".toCharArray());
    Assertions.assertEquals("user1@stud.ntnu.no", user.getEmail());
    Assertions.assertNotNull(user.getPasswordHash());
    Assertions.assertTrue(user.getPasswordHash().length() > 0);
    Assertions.assertEquals(1, user.getId());
    Assertions.assertEquals(Instant.parse("2026-01-01T10:00:00Z"), user.getCreatedAt());
    Assertions.assertEquals(2, user.getNoteList().size());
    Assertions.assertEquals(1, user.getPinnedIds().size());
  }

  @Test
  public void testLoginEndpointFailing() throws Exception {
    when(response.statusCode()).thenReturn(500);

    doReturn(response).when(httpClient).send(any(), any());

    User user = access.login("user1@stud.ntnu.no", "password1".toCharArray());
    Assertions.assertNull(user);
  }

  @Test
  public void testLoginEndpointException() throws Exception {
    when(httpClient.send(any(), any())).thenThrow(new RuntimeException("Test exception"));

    User user = access.login("user1@stud.ntnu.no", "password1".toCharArray());
    Assertions.assertNull(user);
  }

  @Test
  public void testRegisterEndpoint() throws Exception {
    when(response.statusCode()).thenReturn(200);
    when(response.body()).thenReturn("true");

    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.register("user1@stud.ntnu.no", "password1".toCharArray());
    Assertions.assertTrue(result);
  }

  @Test
  public void testRegisterEndpointFailing() throws Exception {
    when(response.statusCode()).thenReturn(500);

    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.register("user1@stud.ntnu.no", "password1".toCharArray());
    Assertions.assertFalse(result);
  }

  @Test
  public void testRegisterEndpointException() throws Exception {
    when(httpClient.send(any(), any())).thenThrow(new RuntimeException("Test exception"));

    boolean result = access.register("user1@stud.ntnu.no", "password1".toCharArray());
    Assertions.assertFalse(result);
  }

  @Test
  public void testAddNoteEndpoint() throws Exception {
    when(response.statusCode()).thenReturn(200);
    when(response.body()).thenReturn("1");
    doReturn(response).when(httpClient).send(any(), any());

    int result = access.addNote(new Note(1));
    Assertions.assertEquals(1, result);
  }

  @Test
  public void testAddNoteEndpointFailing() throws Exception {
    when(response.statusCode()).thenReturn(500);

    doReturn(response).when(httpClient).send(any(), any());

    int result = access.addNote(new Note(1));
    Assertions.assertEquals(-1, result);
  }

  @Test
  public void testAddNoteEndpointException() throws Exception {
    when(httpClient.send(any(), any())).thenThrow(new RuntimeException("Test exception"));

    int result = access.addNote(new Note(1));
    Assertions.assertEquals(-1, result);
  }

  @Test
  public void testUpdateNoteEndpoint() throws Exception {
    when(response.statusCode()).thenReturn(200);
    when(response.body()).thenReturn("true");
    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.updateNote(new Note(1));
    Assertions.assertTrue(result);
  }

  @Test
  public void testUpdateNoteEndpointFailing() throws Exception {
    when(response.statusCode()).thenReturn(500);

    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.updateNote(new Note(1));
    Assertions.assertFalse(result);
  }

  @Test
  public void testUpdateNoteEndpointException() throws Exception {
    when(httpClient.send(any(), any())).thenThrow(new RuntimeException("Test exception"));

    boolean result = access.updateNote(new Note(1));
    Assertions.assertFalse(result);
  }

  @Test
  public void testDeleteNoteEndpoint() throws Exception {
    when(response.statusCode()).thenReturn(200);
    when(response.body()).thenReturn("true");
    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.deleteNote(new Note(1));
    Assertions.assertTrue(result);
  }

  @Test
  public void testDeleteNoteEndpointFailing() throws Exception {
    when(response.statusCode()).thenReturn(500);
    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.deleteNote(new Note(1));
    Assertions.assertFalse(result);
  }

  @Test
  public void testDeleteNoteEndpointException() throws Exception {
    when(httpClient.send(any(), any())).thenThrow(new RuntimeException("Test exception"));

    boolean result = access.deleteNote(new Note(1));
    Assertions.assertFalse(result);
  }

  @Test
  public void testAddPinEndpoint() throws Exception {
    when(response.statusCode()).thenReturn(200);
    when(response.body()).thenReturn("true");
    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.addPin(1, 1);
    Assertions.assertTrue(result);
  }

  @Test
  public void testAddPinEndpointFailing() throws Exception {
    when(response.statusCode()).thenReturn(500);
    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.addPin(1, 1);
    Assertions.assertFalse(result);
  }

  @Test
  public void testAddPinEndpointException() throws Exception {
    when(httpClient.send(any(), any())).thenThrow(new RuntimeException("Test exception"));

    boolean result = access.addPin(1, 1);
    Assertions.assertFalse(result);
  }

  @Test
  public void testRemovePinEndpoint() throws Exception {
    when(response.statusCode()).thenReturn(200);
    when(response.body()).thenReturn("true");
    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.removePin(1, 1);
    Assertions.assertTrue(result);
  }

  @Test
  public void testRemovePinEndpointFailing() throws Exception {
    when(response.statusCode()).thenReturn(500);
    doReturn(response).when(httpClient).send(any(), any());

    boolean result = access.removePin(1, 1);
    Assertions.assertFalse(result);
  }

  @Test
  public void testRemovePinEndpointException() throws Exception {
    when(httpClient.send(any(), any())).thenThrow(new RuntimeException("Test exception"));

    boolean result = access.removePin(1, 1);
    Assertions.assertFalse(result);
  }
}
