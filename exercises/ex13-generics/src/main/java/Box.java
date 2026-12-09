/**
 * Exercise (Chapter 6: Generics) — a custom generic class and a bounded method.
 *
 * Relevant reading: 6.1 Custom Generic Classes, 6.2 bounded type parameters.
 */
public class Box<T> {

  private T item;

  /**
   * Stores {@code item} in this box.
   *
   * @param item the value to store
   */
  public void set(T item) {
    this.item = item;
  }

  /**
   * Returns the value currently stored in this box (or null if none).
   *
   * @return the stored value
   */
  public T get() {
    return item;
  }

  /**
   * Returns whether this box is empty (holds no item).
   *
   * @return true iff no item has been stored
   */
  public boolean isEmpty() {
    return item == null;
  }

  /**
   * Returns the larger of {@code a} and {@code b}. The bound
   * {@code <T extends Comparable<T>>} guarantees the values can be compared with
   * {@code compareTo}.
   *
   * @param a the first value
   * @param b the second value
   * @param <T> a type that is comparable with itself
   * @return whichever of a and b is greater (a if they are equal)
   */
  public static <T extends Comparable<T>> T max(T a, T b) {
    if (a.compareTo(b) >= 0) {
      return a;
    } else {
      return b;
    }
  }
}
