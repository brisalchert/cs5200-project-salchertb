package fitness.controller.commands;

import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for showing the menu with helpful information for the user.
 */
public class ShowMenu implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    view.displayMainMenu();
  }
}
