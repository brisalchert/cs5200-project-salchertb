package fitness.controller.commands.muscle;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting the aliases for a particular muscle.
 */
public class GetMuscleAliases implements Command {
  private final String muscleName;
  private final String muscleGroup;

  /**
   * Constructs a new GetMuscleAliases command with the given muscle name and muscle group name.
   *
   * @param muscleName the muscle name
   * @param muscleGroup the muscle group name
   */
  public GetMuscleAliases(String muscleName, String muscleGroup) {
    this.muscleName = muscleName;
    this.muscleGroup = muscleGroup;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<String> aliasList = model.getMuscleAliases(muscleName, muscleGroup);

    view.displayResultMessage("Muscle Aliases for '" + muscleName + "':\n");

    for (String alias : aliasList) {
      view.displayResultMessage(alias);
    }
  }
}
