package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for getting the currently logged-in user's ID in the Fitness
 * Application.
 */
public class GetUserId implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    int id = model.getUserId();
    view.displayResultMessage("ID for current user: " + id);
  }
}
