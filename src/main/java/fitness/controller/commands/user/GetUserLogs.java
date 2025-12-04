package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.ExerciseLog;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting the exercise logs for the currently logged-in user.
 */
public class GetUserLogs implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<ExerciseLog> logs = model.getUserLogs();
    view.displayResultMessage("Showing logs for user '" + model.getUserDetails().username + "':");

    for (ExerciseLog log : logs) {
      view.displayExerciseLog(log);
    }
  }
}
