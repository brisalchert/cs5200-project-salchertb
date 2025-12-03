package fitness.controller.commands.muscle;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting a list of all muscles stored in the Fitness
 * Application.
 */
public class GetAllMuscles implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<String> muscleList = model.getAllMuscles();

    view.displayResultMessage("Showing all muscles:");

    for (String muscle : muscleList) {
      view.displayResultMessage(muscle);
    }
  }
}
