import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Exercise (Chapter 14: Regular Expressions) — extraction with Pattern and Matcher.
 *
 * Relevant reading: 14.6 Regex in Java, and 14.7 What Can We Do with
 * Regular Expressions?
 */
public class Extractor {

  /**
   * Matches a UofT-style course code.
   */
  private static final Pattern COURSE_CODE =
          Pattern.compile("[A-Z]{3}(\\d{3})[A-Z]\\d[A-Z]");

  /**
   * Matches a simple email address.
   */
  private static final Pattern EMAIL =
          Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

  /**
   * The text used to replace each email address.
   */
  private static final String MASK = "***";

  /**
   * Finds every course code appearing anywhere in text, in order.
   *
   * @param text the text to search
   * @return the course codes found
   */
  public static List<String> findCourseCodes(String text) {
    List<String> results = new ArrayList<>();

    Matcher matcher = COURSE_CODE.matcher(text);

    while (matcher.find()) {
      results.add(matcher.group());
    }

    return results;
  }

  /**
   * Finds just the three-digit number of every course code.
   *
   * @param text the text to search
   * @return the course numbers found
   */
  public static List<String> findCourseNumbers(String text) {
    List<String> results = new ArrayList<>();

    Matcher matcher = COURSE_CODE.matcher(text);

    while (matcher.find()) {
      results.add(matcher.group(1));
    }

    return results;
  }

  /**
   * Returns text with every email address replaced by ***.
   *
   * @param text the text to mask
   * @return the text with each email address replaced
   */
  public static String maskEmails(String text) {
    Matcher matcher = EMAIL.matcher(text);
    return matcher.replaceAll(MASK);
  }
}