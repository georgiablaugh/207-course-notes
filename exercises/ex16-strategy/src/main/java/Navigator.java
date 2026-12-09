/**
 * Exercise (Chapter 12: Design Patterns) — the Strategy pattern.
 *
 * Navigator holds a DirectionGenerator strategy and delegates to it.
 *
 * Relevant reading: 12.3.1. Strategy.
 */
public class Navigator {

  private DirectionGenerator generator;

  /**
   * Creates a Navigator that uses the given strategy.
   *
   * @param generator the direction-generating strategy to start with
   */
  public Navigator(DirectionGenerator generator) {
    this.generator = generator;
  }

  /**
   * Switches to a different strategy.
   *
   * @param generator the new direction-generating strategy
   */
  public void setDirectionGenerator(DirectionGenerator generator) {
    this.generator = generator;
  }

  /**
   * Returns directions to destination by delegating to the current
   * strategy.
   *
   * @param destination where to go
   * @return the directions produced by the current strategy
   */
  public String getDirections(String destination) {
    return generator.getDirections(destination);
  }
}