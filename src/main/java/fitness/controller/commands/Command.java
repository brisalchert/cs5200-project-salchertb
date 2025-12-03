package fitness.controller.commands;

import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This interface represents a command to be executed within the controller for the Fitness
 * Application, acting on the model and the view.
 */
public interface Command {
  /**
   * Executes this command using the provided model and view.
   *
   * @param model the model
   * @param view the view
   */
  void execute(FitnessModel model, FitnessView view);
}
