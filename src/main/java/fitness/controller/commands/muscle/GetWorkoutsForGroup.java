package fitness.controller.commands.muscle;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Workout;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all workouts that involve a muscle group.
 */
public class GetWorkoutsForGroup implements Command {
  private final String muscleGroup;

  /**
   * Constructs a new GetWorkoutsForGroup command with the given muscle group.
   *
   * @param muscleGroup the muscle group name
   */
  public GetWorkoutsForGroup(String muscleGroup) {
    this.muscleGroup = muscleGroup;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Workout> workoutList = model.getWorkoutsForGroup(muscleGroup);

    view.displayResultMessage("Listing workouts for the '" + muscleGroup + "' group:\n");

    for (Workout workout : workoutList) {
      view.displayWorkout(workout);
    }
  }
}
