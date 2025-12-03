package fitness.controller.commands.workout;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all muscles involved in a workout.
 */
public class GetWorkoutMuscles implements Command {
  private final String workoutName;

  /**
   * Constructs a new GetWorkoutMuscles command with the given workout name.
   *
   * @param workoutName the name of the workout
   */
  public GetWorkoutMuscles(String workoutName) {
    this.workoutName = workoutName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<String> muscleList = model.getWorkoutMuscles(workoutName);
    view.displayResultMessage("Showing muscles involved in workout '" + workoutName + "':");

    for (String muscle : muscleList) {
      view.displayMuscle(muscle);
    }
  }
}
