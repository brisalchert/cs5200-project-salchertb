package fitness.controller.commands.muscle;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for getting the number of muscles in a muscle group.
 */
public class GetNumMuscles implements Command {
  private final String muscleGroup;

  /**
   * Constructs a new GetNumMuscles command with the given muscle group.
   *
   * @param muscleGroup the muscle group name
   */
  public GetNumMuscles(String muscleGroup) {
    this.muscleGroup = muscleGroup;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    int numMuscles = model.getNumMuscles(muscleGroup);
    view.displayResultMessage(
        "There are " + numMuscles + " muscles in the '" + muscleGroup + "' group."
    );
  }
}
