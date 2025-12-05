package fitness.controller.commands.help;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for showing a list of all routine commands.
 */
public class ShowRoutineCommands implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    view.displayResultMessage(
        "Showing all routine-related commands:\n"
            + "- [create routine: \"<routine name>\" <involvement level> \"<description>\"]\n\t"
            + "(creates a new routine with the specified information)\n\n"
            + "- [delete routine: \"<routine name>\"]\n\t"
            + "(deletes the routine with the given name)\n\n"
            + "- [add workout: \"<routine name>\" <position> \"<workout name>\" <rest days>]\n\t"
            + "(adds the given workout to the given routine at the specified position)\n\n"
            + "- [remove workout: \"<routine name>\" <position>]\n\t"
            + "(removes the given workout from the given routine at the specified position)\n\n"
            + "- [update workout: \"<routine name>\" <position> <rest days>]\n\t"
            + "(updates the rest days of the workout at this position in the given routine)\n\n"
            + "- [get routine muscles: \"<routine name>\"]\n\t"
            + "(gets a list of all muscles involved in the given routine)\n\n"
            + "- [get routine workouts: \"<routine name>\"]\n\t"
            + "(gets a list of all workouts in the given routine)"
    );
  }
}
