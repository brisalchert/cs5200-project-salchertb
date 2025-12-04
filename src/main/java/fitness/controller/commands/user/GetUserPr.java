package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.ExerciseLog;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command to get the PR for the currently logged-in user for a particular
 * exercise.
 */
public class GetUserPr implements Command {
  private final String exerciseName;

  /**
   * Constructs a new GetUserPr command with the given exercise name.
   *
   * @param exerciseName the name of the exercise
   */
  public GetUserPr(String exerciseName) {
    this.exerciseName = exerciseName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    ExerciseLog log = model.getUserPr(exerciseName);

    if (log == null) {
      view.displayErrorMessage(
          "No recorded log with non-null weight lifted exists for exercise '" + exerciseName + "'"
      );
    } else {
      view.displayExerciseLog(log);
    }
  }
}
