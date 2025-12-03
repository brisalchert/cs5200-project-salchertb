package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for updating the body weight of the currently logged-in user.
 */
public class UpdateBodyWeight implements Command {
  private final Double bodyWeight;

  /**
   * Constructs a new UpdateBodyWeight command with the given body weight.
   *
   * @param bodyWeight the body weight of the user, or null
   */
  public UpdateBodyWeight(Double bodyWeight) {
    this.bodyWeight = bodyWeight;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.updateUserBodyWeight(bodyWeight);
    view.displayResultMessage("Body weight updated to '" + bodyWeight + "'");
  }
}
