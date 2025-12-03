package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Workout;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all workouts created by the currently logged-in
 * user.
 */
public class GetUserWorkouts implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Workout> workoutList = model.getUserWorkouts();
    view.displayResultMessage(
        "Showing workouts created by '" + model.getUserDetails().username + "':"
    );

    for (Workout workout : workoutList) {
      view.displayWorkout(workout);
    }
  }
}
