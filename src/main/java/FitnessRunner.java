import fitness.controller.FitnessController;
import fitness.controller.SynchronousController;
import fitness.model.DatabaseModel;
import fitness.model.FitnessModel;
import fitness.view.ConsoleView;
import fitness.view.FitnessView;
import java.io.InputStreamReader;

/**
 * This class represents the main entry point for the Fitness Tracker application.
 */
public class FitnessRunner {
  /**
   * Runs the Fitness Tracker with the provided command line arguments.
   *
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    FitnessModel model = new DatabaseModel();
    FitnessView view = new ConsoleView();
    FitnessController controller = new SynchronousController(
        new InputStreamReader(System.in), model, view
    );

    controller.go();
  }
}
