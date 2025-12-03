package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.BiologicalSex;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for updating the biological sex of the currently logged-in user.
 */
public class UpdateSex implements Command {
  private final BiologicalSex sex;

  /**
   * Constructs a new UpdateSex command with the given biological sex.
   *
   * @param sex the biological sex of the user, or null
   */
  public UpdateSex(BiologicalSex sex) {
    this.sex = sex;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.updateUserSex(sex);
    view.displayResultMessage("Biological sex updated to '" + sex + "'");
  }
}
