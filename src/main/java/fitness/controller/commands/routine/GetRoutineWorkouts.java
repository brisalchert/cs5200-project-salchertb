package fitness.controller.commands.routine;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Workout;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all workouts in a workout routine.
 */
public class GetRoutineWorkouts implements Command {
  private final String routineName;

  /**
   * Constructs a new GetRoutineWorkouts command with the given routine name.
   *
   * @param routineName the name of the routine
   */
  public GetRoutineWorkouts(String routineName) {
    this.routineName = routineName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Workout> workoutList = model.getRoutineWorkouts(routineName);
    view.displayResultMessage("Showing workouts in routine '" + routineName + "':");

    for (Workout workout : workoutList) {
      view.displayWorkout(workout);
    }
  }
}
