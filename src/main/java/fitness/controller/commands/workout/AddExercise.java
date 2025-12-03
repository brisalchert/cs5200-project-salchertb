package fitness.controller.commands.workout;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for adding an exercise to a workout.
 */
public class AddExercise implements Command {
  private final String exerciseName;
  private final String workoutName;
  private final Integer sets;

  /**
   * Constructs a new AddExercise command with the given exercise, workout, and number of sets.
   *
   * @param exerciseName the name of the exercise
   * @param workoutName the name of the workout
   * @param sets the number of sets, or null
   */
  public AddExercise(String exerciseName, String workoutName, Integer sets) {
    this.exerciseName = exerciseName;
    this.workoutName = workoutName;
    this.sets = sets;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.addExercise(exerciseName, workoutName, sets);
    view.displayResultMessage(
        "Successfully Added exercise '" + exerciseName + "' to workout '" + workoutName + "'"
    );
  }
}
