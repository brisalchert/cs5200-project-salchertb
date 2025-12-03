package fitness.controller.commands.routine;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for adding a workout to a routine.
 */
public class AddWorkout implements Command {
  private final String routineName;
  private final int position;
  private final String workoutName;
  private final int restDays;

  /**
   * Constructs a new AddWorkout command with the given routine name, workout position, workout
   * name, and number of rest days.
   *
   * @param routineName the name of the routine
   * @param position the position index of the workout in the routine (starting at 1)
   * @param workoutName the name of the workout
   * @param restDays the number of rest days after the workout
   */
  public AddWorkout(String routineName, int position, String workoutName, int restDays) {
    this.routineName = routineName;
    this.position = position;
    this.workoutName = workoutName;
    this.restDays = restDays;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.addWorkout(routineName, position, workoutName, restDays);
    view.displayResultMessage(
        "Successfully added workout '" + workoutName + "' to routine '" + routineName + "'"
    );
  }
}
