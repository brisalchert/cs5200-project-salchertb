package fitness.controller.commands.instructor;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Instructor;
import fitness.view.FitnessView;

/**
 * This class represents a command for getting the details of an instructor in the Fitness
 * Application.
 */
public class GetInstructorDetails implements Command {
  private final String socialMediaName;

  /**
   * Constructs a new GetInstructorDetails command with the given social media name.
   *
   * @param socialMediaName the social media name of the instructor
   */
  public GetInstructorDetails(String socialMediaName) {
    this.socialMediaName = socialMediaName;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    Instructor instructor = model.getInstructorDetails(socialMediaName);
    view.displayInstructorDetails(instructor);
  }
}
