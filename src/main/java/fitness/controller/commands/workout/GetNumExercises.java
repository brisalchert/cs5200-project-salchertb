package fitness.controller.commands.workout;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for getting the number of exercises in a workout.
 */
public class GetNumExercises implements Command {
  private final String workoutName;

  /**
   * Constructs a new GetNumExercises command with the given workout name.
   *
   * @param workoutName the name of the workout
   */
  public GetNumExercises(String workoutName) {
    this.workoutName = workoutName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    int numExercises = model.getNumExercises(workoutName);
    view.displayResultMessage("Workout '" + workoutName + "' has " + numExercises + " exercises");
  }
}
