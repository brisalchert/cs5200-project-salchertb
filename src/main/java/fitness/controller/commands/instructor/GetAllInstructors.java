package fitness.controller.commands.instructor;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Instructor;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all instructors represented by the Fitness
 * Application.
 */
public class GetAllInstructors implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Instructor> instructorList = model.getAllInstructors();
    view.displayResultMessage("Showing all instructors:");

    for (Instructor instructor : instructorList) {
      view.displayInstructorDetails(instructor);
    }
  }
}
