package fitness.controller.commands.help;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for showing a list of all instructor commands.
 */
public class ShowInstructorCommands implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    view.displayResultMessage(
        "Showing all instructor-related commands:\n"
            + "- [get all instructors]\n\t(returns a list of all fitness instructors)\n\n"
            + "- [get instructor details: <social media name>]\n\t"
            + "(returns details for the instructor with the given social media name)\n\n"
            + "- [get instructor workouts: <social media name>]\n\t"
            + "(returns all workouts by the instructor with the given social media name)\n\n"
            + "- [get instructor routines: <social media name>]\n\t"
            + "(returns all routines by the instructor with the given social media name)\n\n"
            + "- [get num instructor workouts: <social media name>]\n\t"
            + "(returns the number of workouts by the instructor with the given "
            + "social media name)"
    );
  }
}
