package fitness.controller.commands.routine;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all muscles involved in a workout routine.
 */
public class GetRoutineMuscles implements Command {
  private final String routineName;

  /**
   * Constructs a new GetRoutineMuscles command with the given routine name.
   *
   * @param routineName the name of the routine
   */
  public GetRoutineMuscles(String routineName) {
    this.routineName = routineName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<String> muscleList = model.getRoutineMuscles(routineName);
    view.displayResultMessage("Showing muscles involved in routine '" + routineName + "':");

    for (String muscle : muscleList) {
      view.displayMuscle(muscle);
    }
  }
}
