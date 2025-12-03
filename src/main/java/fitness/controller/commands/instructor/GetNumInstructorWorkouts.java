package fitness.controller.commands.instructor;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for getting the number of workouts created by a particular
 * instructor.
 */
public class GetNumInstructorWorkouts implements Command {
  private final String socialMediaName;

  /**
   * Constructs a new GetNumInstructorWorkouts command with the given social media name.
   *
   * @param socialMediaName the social media name of the instructor
   */
  public GetNumInstructorWorkouts(String socialMediaName) {
    this.socialMediaName = socialMediaName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    int numWorkouts = model.getNumInstructorWorkouts(socialMediaName);
    view.displayResultMessage(
        "There are '" + numWorkouts + "' workouts by the instructor '" + socialMediaName + "'"
    );
  }
}
