package fitness.controller.commands.routine;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for deleting a workout routine from the Fitness Application.
 */
public class DeleteRoutine implements Command {
  private final String routineName;

  /**
   * Constructs a new DeleteRoutine command with the given routine name.
   *
   * @param routineName the name of the routine
   */
  public DeleteRoutine(String routineName) {
    this.routineName = routineName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.deleteRoutine(routineName);
    view.displayResultMessage("Successfully deleted routine '" + routineName + "'");
  }
}
