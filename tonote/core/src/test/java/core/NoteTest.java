package core;

import java.time.Instant;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** Tests for the Note class. */
public class NoteTest {
  private final int testUserId = 1; // User id to pass in Note objects as author id

  @Test
  public void testConstructor() {
    Instant now = Instant.now().minusMillis(10);
    Note note = new Note(testUserId);
    Assertions.assertEquals(0, note.getId());
    Assertions.assertEquals("", note.getTitle());
    Assertions.assertEquals("", note.getContent());
    Assertions.assertTrue(note.getCreatedAt().isAfter(now));
    Assertions.assertTrue(note.getUpdatedAt().isAfter(now));
  }

  @Test
  public void testTitle() {
    Note note = new Note(testUserId);
    Assertions.assertEquals("", note.getTitle());
    Assertions.assertEquals(note.getCreatedAt(), note.getUpdatedAt());

    // Wait for a moment to ensure that the updatedAt timestamp will be different from createdAt
    try {
      Thread.sleep(10); // Sleep for 10 milliseconds
    } catch (InterruptedException e) {
      e.printStackTrace();
    }

    note.setTitle("Test Title");
    Assertions.assertEquals("Test Title", note.getTitle());
    Assertions.assertTrue(note.getCreatedAt().isBefore(note.getUpdatedAt()));

    // Setting the title to the same value should not update the updatedAt timestamp
    Instant beforeUpdate = note.getUpdatedAt();
    note.setTitle(note.getTitle());
    Instant afterUpdate = note.getUpdatedAt();
    Assertions.assertEquals(beforeUpdate, afterUpdate);
  }

  @Test
  public void testContent() {
    Note note = new Note(testUserId);
    Assertions.assertEquals("", note.getTitle());
    Assertions.assertEquals(note.getCreatedAt(), note.getUpdatedAt());

    // Wait for a moment to ensure that the updatedAt timestamp will be different from createdAt
    try {
      Thread.sleep(10); // Sleep for 10 milliseconds
    } catch (InterruptedException e) {
      e.printStackTrace();
    }

    note.setContent("Test Content");
    Assertions.assertEquals("Test Content", note.getContent());
    Assertions.assertTrue(note.getCreatedAt().isBefore(note.getUpdatedAt()));

    // Setting the content to the same value should not update the updatedAt timestamp
    Instant beforeUpdate = note.getUpdatedAt();
    note.setContent(note.getContent());
    Instant afterUpdate = note.getUpdatedAt();
    Assertions.assertEquals(beforeUpdate, afterUpdate);
  }
}
