package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.ExerciseLog;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for logging a user exercise performance in the Fitness
 * Application.
 */
public class LogExercise implements Command {
  private final ExerciseLog log;

  /**
   * Constructs a new LogExercise command with the given exercise log.
   *
   * @param log the exercise log details
   */
  public LogExercise(ExerciseLog log) {
    this.log = log;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    String result = model.logUserExercise(log);
    view.displayResultMessage(result);
  }
}
