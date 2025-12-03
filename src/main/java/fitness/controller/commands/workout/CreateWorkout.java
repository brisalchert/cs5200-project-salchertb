package fitness.controller.commands.workout;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Workout;
import fitness.view.FitnessView;

/**
 * This class represents a command for creating a new workout in the Fitness Application.
 */
public class CreateWorkout implements Command {
  private final Workout.WorkoutBuilder workoutBuilder;

  /**
   * Constructs a new CreateWorkoutCommand with the given workout builder.
   *
   * @param workoutBuilder the workout builder
   */
  public CreateWorkout(Workout.WorkoutBuilder workoutBuilder) {
    this.workoutBuilder = workoutBuilder;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    workoutBuilder.creatorId(model.getUserId());
    Workout workout = workoutBuilder.build();
    model.createWorkout(workout);
    view.displayResultMessage("Successfully created workout '" + workout.name + "'");
  }
}
