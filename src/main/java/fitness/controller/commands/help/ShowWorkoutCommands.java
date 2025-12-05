package fitness.controller.commands.help;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for showing a list of all workout commands.
 */
public class ShowWorkoutCommands implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    view.displayResultMessage(
        "Showing all workout-related commands:\n"
            + "- [create workout: \"<workout name>\" <workout type> <duration> \"<description>\"]"
            + "\n\t(creates a new workout with the specified parameters)\n\n"
            + "- [delete workout: \"<workout name>\"]\n\t"
            + "(deletes the workout with the specified name)\n\n"
            + "- [add exercise: \"<exercise name>\" \"<workout name>\" <number of sets>]\n\t"
            + "(adds the given exercise to the given workout with the provided number of sets)\n\n"
            + "- [remove exercise: \"<exercise name>\" \"<workout name>\"]\n\t"
            + "(removes the given exercise from the given workout)\n\n"
            + "- [update exercise: \"<exercise name>\" \"<workout name>\" <number of sets>]\n\t"
            + "(updates the given exercise in the given workout with a new number of sets)\n\n"
            + "- [get num exercises: \"<workout name>\"]\n\t"
            + "(returns the number of exercises in the given workout)\n\n"
            + "- [get workout exercises: \"<workout name>\"]\n\t"
            + "(returns a list of all exercises in the given workout)\n\n"
            + "- [get workout muscles: \"<workout name>\"]\n\t"
            + "(returns a list of all muscles involved in the given workout)"
    );
  }
}
