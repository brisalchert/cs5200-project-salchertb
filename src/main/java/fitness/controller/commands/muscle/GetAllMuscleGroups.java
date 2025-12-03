package fitness.controller.commands.muscle;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all muscle groups stored in the Fitness Application.
 */
public class GetAllMuscleGroups implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<String> muscleGroups = model.getAllMuscleGroups();

    view.displayResultMessage("Showing all muscle groups:");

    for (String group : muscleGroups) {
      view.displayResultMessage(group);
    }
  }
}
