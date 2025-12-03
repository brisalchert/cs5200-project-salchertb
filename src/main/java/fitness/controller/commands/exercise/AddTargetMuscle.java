package fitness.controller.commands.exercise;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for adding a target muscle to an exercise.
 */
public class AddTargetMuscle implements Command {
  private final String exerciseName;
  private final String muscleName;
  private final String muscleGroup;

  /**
   * Constructs a new AddTargetMuscle command with the given exercise and muscle.
   *
   * @param exerciseName the name of the exercise
   * @param muscleName the name of the muscle
   * @param muscleGroup the name of the muscle group
   */
  public AddTargetMuscle(String exerciseName, String muscleName, String muscleGroup) {
    this.exerciseName = exerciseName;
    this.muscleName = muscleName;
    this.muscleGroup = muscleGroup;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.addTargetMuscle(exerciseName, muscleName, muscleGroup);
    view.displayResultMessage(
        "Successfully added '" + muscleName + "' as target muscle for '" + exerciseName + "'"
    );
  }
}
