package security;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** Test class for PasswordAuthentication. */
public class PasswordAuthenticationTest {
  PasswordAuthentication passwordAuthentication = new PasswordAuthentication();

  @Test
  public void testConstructor() {
    PasswordAuthentication pa = new PasswordAuthentication();
    Assertions.assertNotNull(pa);
    ;

    PasswordAuthentication paWithCost = new PasswordAuthentication(12);
    Assertions.assertNotNull(paWithCost);

    Assertions.assertThrows(IllegalArgumentException.class, () -> new PasswordAuthentication(-1));
  }

  @Test
  public void testPasswordAuthentication() {
    String password = "mySecurePassword";
    String hashedPassword = passwordAuthentication.hash(password.toCharArray());

    // Verify that the hashed password is not the same as the original password
    Assertions.assertNotEquals(hashedPassword, password);

    // Verify that the password matches the hashed password
    Assertions.assertTrue(
        passwordAuthentication.authenticate(password.toCharArray(), hashedPassword));

    // Verify that an incorrect password does not match the hashed password
    Assertions.assertFalse(
        passwordAuthentication.authenticate("wrongPassword".toCharArray(), hashedPassword));
  }
}
