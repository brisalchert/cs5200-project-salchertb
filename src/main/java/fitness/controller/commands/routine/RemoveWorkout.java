package fitness.controller.commands.routine;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for removing a workout from a routine.
 */
public class RemoveWorkout implements Command {
  private final String routineName;
  private final int position;

  /**
   * Constructs a new RemoveWorkout command with the given routine name and workout position.
   *
   * @param routineName the name of the routine
   * @param position the position index of the workout in the routine to remove (starting at 1)
   */
  public RemoveWorkout(String routineName, int position) {
    this.routineName = routineName;
    this.position = position;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.removeWorkout(routineName, position);
    view.displayResultMessage(
        "Successfully removed workout at position '" + position
            + "' from routine '" + routineName + "'"
    );
  }
}
