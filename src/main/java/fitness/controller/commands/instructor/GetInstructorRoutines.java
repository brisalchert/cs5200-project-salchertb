package fitness.controller.commands.instructor;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Routine;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all routines created by a particular instructor.
 */
public class GetInstructorRoutines implements Command {
  private final String socialMediaName;

  /**
   * Constructs a new GetInstructorRoutines command with the given social media name.
   *
   * @param socialMediaName the social media name of the instructor
   */
  public GetInstructorRoutines(String socialMediaName) {
    this.socialMediaName = socialMediaName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Routine> routineList = model.getInstructorRoutines(socialMediaName);
    view.displayResultMessage("Showing routines by instructor '" + socialMediaName + "':");

    for (Routine routine : routineList) {
      view.displayRoutine(routine);
    }
  }
}
