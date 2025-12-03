package fitness.controller.commands.workout;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for removing an exercise from a workout.
 */
public class RemoveExercise implements Command {
  private final String exerciseName;
  private final String workoutName;

  /**
   * Constructs a new RemoveExercise command with the given exercise name and workout name.
   *
   * @param exerciseName the name of the exercise
   * @param workoutName the name of the workout
   */
  public RemoveExercise(String exerciseName, String workoutName) {
    this.exerciseName = exerciseName;
    this.workoutName = workoutName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.removeExercise(workoutName, exerciseName);
    view.displayResultMessage(
        "Successfully removed exercise '" + exerciseName + "' from workout '" + workoutName + "'"
    );
  }
}
