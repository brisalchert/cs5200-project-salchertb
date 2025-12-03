package fitness.controller.commands.exercise;

import fitness.controller.commands.Command;
import fitness.model.Exercise;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all exercises stored by the Fitness Application.
 */
public class GetAllExercises implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Exercise> exerciseList = model.getAllExercises();
    view.displayResultMessage("Showing all exercises:");

    for (Exercise exercise : exerciseList) {
      view.displayExercise(exercise);
    }
  }
}
