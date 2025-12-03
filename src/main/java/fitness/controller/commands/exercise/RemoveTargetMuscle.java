package fitness.controller.commands.exercise;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for removing a target muscle from an exercise.
 */
public class RemoveTargetMuscle implements Command {
  private final String exerciseName;
  private final String muscleName;
  private final String muscleGroup;

  /**
   * Constructs a new RemoveTargetMuscle command with the given exercise and muscle.
   *
   * @param exerciseName the name of the exercise
   * @param muscleName the name of the muscle
   * @param muscleGroup the name of the muscle group
   */
  public RemoveTargetMuscle(String exerciseName, String muscleName, String muscleGroup) {
    this.exerciseName = exerciseName;
    this.muscleName = muscleName;
    this.muscleGroup = muscleGroup;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.removeTargetMuscle(exerciseName, muscleName, muscleGroup);
    view.displayResultMessage(
        "Successfully removed '" + muscleName + "' as target muscle for '" + exerciseName + "'"
    );
  }
}
