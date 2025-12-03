package fitness.controller.commands.workout;

import fitness.controller.commands.Command;
import fitness.model.Exercise;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all exercises involved in a workout.
 */
public class GetWorkoutExercises implements Command {
  private final String workoutName;

  /**
   * Constructs a new GetWorkoutExercises command with the given workout name.
   *
   * @param workoutName the name of the workout
   */
  public GetWorkoutExercises(String workoutName) {
    this.workoutName = workoutName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Exercise> exerciseList = model.getWorkoutExercises(workoutName);
    view.displayResultMessage("Showing exercises for workout '" +  workoutName + "':");

    for (Exercise exercise : exerciseList) {
      view.displayExercise(exercise);
    }
  }
}
