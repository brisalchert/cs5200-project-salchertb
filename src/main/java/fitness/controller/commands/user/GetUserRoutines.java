package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Routine;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all workout routines created by the currently
 * logged-in user.
 */
public class GetUserRoutines implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Routine> routineList = model.getUserRoutines();
    view.displayResultMessage(
        "Showing routines created by '" + model.getUserDetails().username + "':"
    );

    for (Routine routine : routineList) {
      view.displayRoutine(routine);
    }
  }
}
