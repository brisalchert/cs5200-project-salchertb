package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for updating the age of the currently logged-in user.
 */
public class UpdateAge implements Command {
  private final Integer age;

  /**
   * Constructs a new UpdateAge command with the given age.
   *
   * @param age the age of the user, or null
   */
  public UpdateAge(Integer age) {
    this.age = age;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.updateUserAge(age);
    view.displayResultMessage("Age updated to '" + age + "'");
  }
}
