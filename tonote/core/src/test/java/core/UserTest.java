package core;

import java.time.Instant;
import java.util.ArrayList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** Tests for the User class. */
public class UserTest {
  private final int testUserId = 1; // User id to pass in Note objects as author id

  private User makeUser() {
    return new User("user1@example.com", "password".toCharArray());
  }

  @Test
  public void testConstructor() {
    User user = makeUser();
    Assertions.assertEquals(user.getId(), -1);
    Assertions.assertEquals(user.getEmail(), "user1@example.com");
    Assertions.assertNotNull(user.getPasswordHash());
    Assertions.assertNotNull(user.getCreatedAt());
    Assertions.assertNotNull(user.getNoteList());
    Assertions.assertNotNull(user.getPinnedIds());
    Assertions.assertEquals(0, user.getNoteList().size());
    Assertions.assertEquals(0, user.getPinnedIds().size());
  }

  @Test
  public void testConstructorWithData() {
    User user =
        new User(
            1,
            "user1@example.com",
            "$31$16$JYH3YkG91EKqyOT1c9QTUWPz1v43CCMXIZjfzi24gXA",
            Instant.now(),
            null,
            null);
    Assertions.assertEquals(user.getId(), 1);
    Assertions.assertEquals(user.getEmail(), "user1@example.com");
    Assertions.assertNotNull(user.getPasswordHash());
    Assertions.assertNotNull(user.getCreatedAt());
    Assertions.assertNotNull(user.getNoteList());
    Assertions.assertNotNull(user.getPinnedIds());
    Assertions.assertEquals(0, user.getNoteList().size());
    Assertions.assertEquals(0, user.getPinnedIds().size());
  }

  @Test
  public void testSetAndGetId() {
    User user = makeUser();
    user.setId(1);
    Assertions.assertEquals(1, user.getId());
  }

  @Test
  public void testAddNote() {
    User user = makeUser();
    Note note = new Note(testUserId);
    note.setId(1);

    user.addNote(note);

    Assertions.assertEquals(1, user.getNoteList().size());
    Assertions.assertEquals(note, user.getNoteList().getNote(0));
  }

  @Test
  public void testAddPinnedNote() {
    User user = makeUser();
    Note note = new Note(testUserId);
    note.setId(1);

    user.addNote(note);
    user.addPinnedNote(note);

    Assertions.assertEquals(1, user.getPinnedIds().size());
    Assertions.assertEquals(note.getId(), user.getPinnedIds().get(0));
  }

  @Test
  public void testAddPinnedNoteNotInNoteList() {
    User user = makeUser();
    Note note = new Note(testUserId);
    note.setId(1);

    Assertions.assertThrows(
        IllegalArgumentException.class,
        () -> {
          user.addPinnedNote(note);
        });
  }

  @Test
  public void testAddPinnedNoteNull() {
    User user = makeUser();

    Assertions.assertThrows(
        IllegalArgumentException.class,
        () -> {
          user.addPinnedNote(null);
        });
  }

  @Test
  public void testGetNoteList() {
    User user = makeUser();
    NoteList noteList = user.getNoteList();

    Assertions.assertNotNull(noteList);
    Assertions.assertEquals(0, noteList.size());

    Note note = new Note(testUserId);
    note.setId(1);
    user.addNote(note);

    Assertions.assertEquals(1, user.getNoteList().size());
  }

  @Test
  public void testGetPinnedIds() {
    User user = makeUser();
    ArrayList<Integer> pinnedIds = user.getPinnedIds();

    Assertions.assertNotNull(pinnedIds);
    Assertions.assertEquals(0, pinnedIds.size());

    Note note = new Note(testUserId);
    note.setId(1);
    user.addNote(note);
    user.addPinnedNote(note);

    Assertions.assertEquals(1, user.getPinnedIds().size());
  }

  @Test
  public void testComparePasswords() {
    User user = makeUser();
    String correctPassword = "password";
    String wrongPassword = "wrongPassword";

    Assertions.assertFalse(user.comparePassword(wrongPassword.toCharArray()));
    Assertions.assertTrue(user.comparePassword(correctPassword.toCharArray()));
  }
}
