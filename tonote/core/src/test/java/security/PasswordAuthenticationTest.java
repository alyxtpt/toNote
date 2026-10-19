package security;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/** Test class for PasswordAuthentication. */
public class PasswordAuthenticationTest {
  PasswordAuthentication passwordAuthentication = new PasswordAuthentication();

  @Test
  public void testConstructor() {
    PasswordAuthentication pa = new PasswordAuthentication();
    Assertions.assertNotNull(pa);

    PasswordAuthentication paWithCost = new PasswordAuthentication(12);
    Assertions.assertNotNull(paWithCost);

    Assertions.assertThrows(IllegalArgumentException.class, () -> new PasswordAuthentication(-1));
    Assertions.assertThrows(IllegalArgumentException.class, () -> new PasswordAuthentication(31));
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

    Assertions.assertThrows(
        IllegalArgumentException.class,
        () -> passwordAuthentication.authenticate(password.toCharArray(), "invalidHash"));
  }

  @Test
  public void testHashing() {
    // Test with a non-existent algorithm
    IllegalStateException ex =
        Assertions.assertThrows(
            IllegalStateException.class,
            () -> PasswordAuthentication.pbkdf2("pw".toCharArray(), new byte[16], 1, "NoSuchAlgo"));
    Assertions.assertInstanceOf(NoSuchAlgorithmException.class, ex.getCause());

    // DES has a SecretKeyFactory, but it doesn't accept a PBEKeySpec
    IllegalStateException ex2 =
        Assertions.assertThrows(
            IllegalStateException.class,
            () -> PasswordAuthentication.pbkdf2("pw".toCharArray(), new byte[16], 1, "DES"));
    Assertions.assertInstanceOf(InvalidKeySpecException.class, ex2.getCause());
  }

  @Test
  public void testMain() {
    String[] args = {};
    PasswordAuthentication.main(args);
  }
}
