package fitness.controller.commands.exercise;

import fitness.controller.commands.Command;
import fitness.model.Exercise;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for creating a new exercise in the Fitness Application.
 */
public class CreateExercise implements Command {
  private final Exercise exercise;

  /**
   * Constructs a new CreateExercise command with the given exercise info.
   *
   * @param exercise the exercise info
   */
  public CreateExercise(Exercise exercise) {
    this.exercise = exercise;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.createExercise(exercise);
    view.displayResultMessage("Successfully created exercise '" + exercise.name + "'");
  }
}
