package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.User;
import fitness.view.FitnessView;

/**
 * This class represents a command for getting the details associated with the currently logged-in
 * user.
 */
public class GetUserDetails implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    User details = model.getUserDetails();
    view.displayUserDetails(details);
  }
}
