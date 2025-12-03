package fitness.controller.commands.exercise;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Routine;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all exercise routines that include a certain
 * exercise.
 */
public class GetRoutinesWithExercise implements Command {
  private final String exerciseName;

  /**
   * Constructs a new GetRoutinesWithExercise command with the given exercise name.
   *
   * @param exerciseName the name of the exercise
   */
  public GetRoutinesWithExercise(String exerciseName) {
    this.exerciseName = exerciseName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Routine> routineList = model.getRoutinesWithExercise(exerciseName);
    view.displayResultMessage("Showing routines involving the '" + exerciseName + "' exercise:");

    for (Routine routine : routineList) {
      view.displayRoutine(routine);
    }
  }
}
