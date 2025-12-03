package fitness.controller;

/**
 * This interface represents the behaviors offered by an MVC controller for the Fitness Application.
 * The controller should have references to the model and view and is responsible for communication
 * between the two.
 */
public interface FitnessController {
  /**
   * Passes application control to the controller and starts the MVC application.
   */
  void go();
}
