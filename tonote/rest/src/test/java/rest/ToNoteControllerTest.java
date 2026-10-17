package rest;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import core.Note;
import core.User;
import dtos.PinRequest;
import dtos.UserAuthRequest;
import java.time.Instant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

/** Tests for the ToNoteController class. */
@WebMvcTest(controllers = ToNoteController.class, properties = "tonote.use-test-database=true")
public class ToNoteControllerTest {
  @Autowired MockMvc mockMvc;

  private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

  @Test
  public void testLoginEndpoint() throws Exception {
    String json =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/tonote/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        gson.toJson(
                            new UserAuthRequest("user1@stud.ntnu.no", "password1".toCharArray()))))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    User user = gson.fromJson(json, User.class);
    Assertions.assertEquals("user1@stud.ntnu.no", user.getEmail());
    Assertions.assertNotNull(user.getPasswordHash());
    Assertions.assertTrue(user.getPasswordHash().length() > 0);
    Assertions.assertEquals(1, user.getId());
    Assertions.assertEquals(Instant.parse("2026-01-01T10:00:00Z"), user.getCreatedAt());
    Assertions.assertEquals(2, user.getNoteList().size());
    Assertions.assertEquals(1, user.getPinnedIds().size());
  }

  @Test
  public void testLoginEndpointNonExistentUser() throws Exception {
    String json =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/tonote/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        gson.toJson(
                            new UserAuthRequest(
                                "invalid@example.com", "invalidpassword".toCharArray()))))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    User user = gson.fromJson(json, User.class);
    Assertions.assertEquals(null, user);
  }

  @Test
  public void testLoginEndpointWithInvalidCredentials() throws Exception {
    String json =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/tonote/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        gson.toJson(
                            new UserAuthRequest(
                                "user1@stud.ntnu.no", "invalidpassword".toCharArray()))))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    User user = gson.fromJson(json, User.class);
    Assertions.assertEquals(null, user);
  }

  @Test
  public void testRegisterEndpoint() throws Exception {
    String json =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/tonote/register")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        gson.toJson(
                            new UserAuthRequest("user3@stud.ntnu.no", "password3".toCharArray()))))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    Boolean created = gson.fromJson(json, Boolean.class);
    Assertions.assertEquals(true, created);
  }

  @Test
  public void testRegisterEndpointWithExistingEmail() throws Exception {
    String json =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/tonote/register")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        gson.toJson(
                            new UserAuthRequest("user1@stud.ntnu.no", "password1".toCharArray()))))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    Boolean created = gson.fromJson(json, Boolean.class);
    Assertions.assertEquals(false, created);
  }

  @Test
  public void testPostNotesEndpoint() throws Exception {
    String json =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/tonote/notes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(gson.toJson(new Note(1))))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    Integer noteId = gson.fromJson(json, Integer.class);
    Assertions.assertTrue(noteId > 0);
  }

  @Test
  public void testUpdateNotesEndpoint() throws Exception {
    String userJson =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/tonote/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        gson.toJson(
                            new UserAuthRequest("user1@stud.ntnu.no", "password1".toCharArray()))))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    User user = gson.fromJson(userJson, User.class);
    Note note = user.getNoteList().getNote(0);
    note.setTitle("Updated Title");
    note.setContent("Updated Content");

    String updateJson =
        mockMvc
            .perform(
                MockMvcRequestBuilders.put("/tonote/notes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(gson.toJson(note)))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    Boolean updated = gson.fromJson(updateJson, Boolean.class);
    Assertions.assertTrue(updated);
  }

  @Test
  public void testDeleteNotesEndpoint() throws Exception {
    Note note = new Note(1);
    note.setId(1);

    String json =
        mockMvc
            .perform(
                MockMvcRequestBuilders.delete("/tonote/notes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(gson.toJson(note)))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    Boolean deleted = gson.fromJson(json, Boolean.class);
    Assertions.assertTrue(deleted);
  }

  @Test
  public void testAddPinEndpoint() throws Exception {
    // Note 2 is not pinned by user 1, so we can add a pin for it
    PinRequest request = new PinRequest(2, 1);

    String json =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/tonote/pins")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(gson.toJson(request)))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    Boolean added = gson.fromJson(json, Boolean.class);
    Assertions.assertTrue(added);
  }

  @Test
  public void testRemovePinEndpoint() throws Exception {
    // Note 1 is pinned by user 1, so we can remove the pin for it
    PinRequest request = new PinRequest(1, 1);

    String json =
        mockMvc
            .perform(
                MockMvcRequestBuilders.delete("/tonote/pins")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(gson.toJson(request)))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    Boolean removed = gson.fromJson(json, Boolean.class);
    Assertions.assertTrue(removed);
  }
}
