package fitness.controller.commands.routine;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for updating the number of rest days after a workout in a
 * routine.
 */
public class UpdateWorkout implements Command {
  private final String routineName;
  private final int position;
  private final int restDays;

  /**
   * Constructs a new UpdateWorkout command with the given routine name, workout position, and
   * number of rest days.
   *
   * @param routineName the name of the routine
   * @param position the position index of the workout in the routine (starting at 1)
   * @param restDays the number of rest days after the workout
   */
  public UpdateWorkout(String routineName, int position, int restDays) {
    this.routineName = routineName;
    this.position = position;
    this.restDays = restDays;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.updateWorkout(routineName, position, restDays);
    view.displayResultMessage(
        "Successfully updated rest days of workout at position '"
            + position + "' in routine '" + routineName + "'"
    );
  }
}
