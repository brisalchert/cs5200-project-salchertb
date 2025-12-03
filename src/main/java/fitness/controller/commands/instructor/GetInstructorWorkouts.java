package fitness.controller.commands.instructor;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Workout;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all workouts created by a particular instructor.
 */
public class GetInstructorWorkouts implements Command {
  private final String socialMediaName;

  /**
   * Constructs a new GetInstructorWorkouts command with the given social media name.
   *
   * @param socialMediaName the social media name of the instructor
   */
  public GetInstructorWorkouts(String socialMediaName) {
    this.socialMediaName = socialMediaName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Workout> workoutList = model.getInstructorWorkouts(socialMediaName);
    view.displayResultMessage("Showing workouts by instructor '" + socialMediaName + "':");

    for (Workout workout : workoutList) {
      view.displayWorkout(workout);
    }
  }
}
