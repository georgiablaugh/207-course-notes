/**
 * Exercise (Chapter 9: Design Principles) — the Dependency Inversion Principle.
 *
 * Manager depends on the IWorker abstraction rather than a concrete
 * implementation of Worker.
 *
 * Relevant reading: 9.2.5. DIP.
 */
public class Manager {

  private IWorker worker;

  /**
   * Sets the worker that this manager manages.
   *
   * @param worker the worker to manage
   */
  public void setWorker(IWorker worker) {
    this.worker = worker;
  }

  /**
   * Manages the current worker by telling them to do their work.
   *
   * @return a description of the work that was done
   */
  public String manage() {
    return worker.work();
  }
}
