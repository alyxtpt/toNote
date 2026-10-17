package dtos;

/** A record representing a user authentication request. */
public record UserAuthRequest(String email, char[] password) {}
