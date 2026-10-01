package core;

import java.time.Instant;

/** A simple note. */
public class Note {
  private int id = 0;
  private String title = "";
  private String content = "";
  private Instant createdAt;
  private Instant updatedAt;
  private int authorId;

  /** Creates a new empty note. */
  public Note(int authorId) {
    Instant now = Instant.now();
    this.createdAt = now;
    this.updatedAt = now;
    this.authorId = authorId;
  }

  /** Creates a new note from the data in the database. */
  public Note(
      int id, String title, String content, int authorId, Instant createdAt, Instant updatedAt) {
    this.id = id;
    this.title = title;
    this.content = content;
    this.authorId = authorId;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  /**
   * Returns the id of the note.
   *
   * @return the id of the note
   */
  public int getId() {
    return this.id;
  }

  /**
   * Sets the id of the note.
   *
   * @param id the id of the note
   */
  public void setId(int id) {
    this.id = id;
  }

  /**
   * Returns the title of the note.
   *
   * @return the title of the note
   */
  public String getTitle() {
    return this.title;
  }

  /**
   * Sets the title of the note.
   *
   * @param title the title of the note
   */
  public void setTitle(String title) {
    if (title.equals(this.title)) {
      return;
    }

    this.title = title;
    this.updatedAt = Instant.now();
  }

  /**
   * Returns the content of the note.
   *
   * @return the content of the note
   */
  public String getContent() {
    return this.content;
  }

  /**
   * Sets the content of the note.
   *
   * @param content the content of the note
   */
  public void setContent(String content) {
    if (content.equals(this.content)) {
      return;
    }
    this.content = content;
    this.updatedAt = Instant.now();
  }

  /**
   * Returns the creation time of the note.
   *
   * @return the creation time of the note
   */
  public Instant getCreatedAt() {
    return this.createdAt;
  }

  /**
   * Returns the last update time of the note.
   *
   * @return the last update time of the note
   */
  public Instant getUpdatedAt() {
    return this.updatedAt;
  }

  /**
   * Returns the author id of the note.
   *
   * @return the author id of the note
   */
  public int getAuthorId() {
    return this.authorId;
  }

  /**
   * Sets the author id of the note.
   *
   * @param authorId the author id of the note
   */
  public void setAuthorId(int authorId) {
    this.authorId = authorId;
  }

  @Override
  public String toString() {
    return title.isBlank() ? "Untitled" : title;
  }
}
