package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.time.LocalDate;

/**
 * This class represents a command for logging a user exercise performance in the Fitness
 * Application.
 */
public class LogExercise implements Command {
  private final String exerciseName;
  private final LocalDate date;
  private final Double weight;
  private final Integer reps;

  /**
   * Constructs a new LogExercise command with the given exercise name, date of performance,
   * weight lifted, and number of reps.
   *
   * @param exerciseName the name of the exercise
   * @param date the date the exercise was performed
   * @param weight the weight lifted, or null
   * @param reps the number of repetitions performed, or null
   */
  public LogExercise(String exerciseName, LocalDate date, Double weight, Integer reps) {
    this.exerciseName = exerciseName;
    this.date = date;
    this.weight = weight;
    this.reps = reps;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    String result = model.logUserExercise(exerciseName, date, weight, reps);
    view.displayResultMessage(result);
  }
}
