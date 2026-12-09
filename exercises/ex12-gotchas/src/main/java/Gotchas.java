/**
 * Exercise (Chapter 5: Java Gotchas and Subtleties) — shadowing, array copying,
 * and autoboxing.
 *
 * Relevant reading: 5.1 Shadowing, 5.2 Array Copy, 5.3 Autoboxing.
 */
public class Gotchas {

  private String name = "";

  /**
   * Returns this object's name.
   *
   * @return the current name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets this object's name (Chapter 5.1: shadowing).
   *
   * @param name the new name
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Returns an independent deep copy of a 2-D array
   * (Chapter 5.2: array copy).
   *
   * @param grid a 2-D array
   * @return a copy whose inner arrays are also copies
   */
  public static int[][] deepCopy(int[][] grid) {
    int[][] copy = new int[grid.length][];

    for (int i = 0; i < grid.length; i++) {
      copy[i] = grid[i].clone();
    }

    return copy;
  }

  /**
   * Returns whether two Integers represent the same int value
   * (Chapter 5.3: autoboxing).
   *
   * @param a the first value
   * @param b the second value
   * @return true iff a and b hold the same int value
   */
  public static boolean sameValue(Integer a, Integer b) {
    return a.equals(b);
  }
}