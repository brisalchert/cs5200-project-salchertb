package fitness.controller.commands.workout;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for deleting a workout from the Fitness Application.
 */
public class DeleteWorkout implements Command {
  private final String workoutName;

  /**
   * Constructs a new DeleteWorkout command with the given workout name.
   *
   * @param workoutName the name of the workout
   */
  public DeleteWorkout(String workoutName) {
    this.workoutName = workoutName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.deleteWorkout(workoutName);
    view.displayResultMessage("Successfully deleted workout '" + workoutName + "'");
  }
}
