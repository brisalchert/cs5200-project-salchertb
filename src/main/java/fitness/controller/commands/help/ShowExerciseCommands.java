package fitness.controller.commands.help;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for showing a list of all exercise commands.
 */
public class ShowExerciseCommands implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    view.displayResultMessage(
        "Showing all exercise-related commands:\n"
            + "- [create exercise: \"<exercise name>\" "
            + "<difficulty> \"<description>\" \"<equipment name>]\n\t"
            + "(creates a new exercise with the given parameters)\n\n"
            + "- [add target muscle: \"<exercise name>\" <muscle name> <muscle group>]\n\t"
            + "(adds the given target muscle to the given exercise)\n\n"
            + "- [remove target muscle: \"<exercise name>\" <muscle name> <muscle group>]\n\t"
            + "(removes the given target muscle from the given exercise)\n\n"
            + "- [get all exercises]\n\t(returns a list of all exercises)\n\n"
            + "- [get routines with exercise: \"<exercise name>\"]\n\t"
            + "(returns a list of all routines with the given exercise)"
    );
  }
}
