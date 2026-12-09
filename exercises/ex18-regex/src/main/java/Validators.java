/**
 * Exercise (Chapter 14: Regular Expressions) — writing patterns and matching.
 *
 * Relevant reading: 14.6. Regex in Java (and 14.4 for identifier patterns).
 */
public class Validators {

  /**
   * Returns whether input looks like an email address.
   *
   * @param input the string to test
   * @return true iff input matches the email pattern
   */
  public static boolean isEmail(String input) {
    return input.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
  }

  /**
   * Returns whether input is a phone number of the form NNN-NNN-NNNN.
   *
   * @param input the string to test
   * @return true iff input matches the phone-number pattern
   */
  public static boolean isPhoneNumber(String input) {
    return input.matches("\\d{3}-\\d{3}-\\d{4}");
  }

  /**
   * Returns whether input matches the described Java variable name pattern.
   *
   * @param input the string to test
   * @return true iff input matches the identifier pattern
   */
  public static boolean isJavaVariableName(String input) {
    return input.matches("[A-Za-z_$][A-Za-z0-9_$]*");
  }
}