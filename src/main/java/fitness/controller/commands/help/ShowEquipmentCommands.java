package fitness.controller.commands.help;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for showing a list of all equipment commands.
 */
public class ShowEquipmentCommands implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    view.displayResultMessage(
        "Showing all equipment-related commands:\n"
        + "- [get all equipment]\n\t(returns all exercise equipment)"
    );
  }
}
