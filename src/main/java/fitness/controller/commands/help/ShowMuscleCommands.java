package fitness.controller.commands.help;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for showing a list of all muscle commands.
 */
public class ShowMuscleCommands implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    view.displayResultMessage(
        "Showing all muscle-related commands:\n"
            + "- [get all muscle groups]\n\t(returns a list of all muscle group names)\n\n"
            + "- [get all muscles]\n\t(returns a list of all muscle names)\n\n"
            + "- [get muscle aliases: <muscle name> <group name>]\n\t"
            + "(returns all known aliases for the given muscle)\n\n"
            + "- [get num muscles: <muscle group>]\n\t"
            + "(returns the number of muscles in the given muscle group)\n\n"
            + "- [get workouts for group: <muscle group>]\n\t"
            + "(returns a list of all workouts involving the given muscle group)"
    );
  }
}
