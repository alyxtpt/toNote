package dtos;

/** A request to add or remove a pin from a note. */
public record PinRequest(int noteId, int userId) {}
