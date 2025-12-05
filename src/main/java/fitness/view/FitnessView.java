package fitness.view;

import fitness.model.Equipment;
import fitness.model.Exercise;
import fitness.model.ExerciseLog;
import fitness.model.Instructor;
import fitness.model.Routine;
import fitness.model.User;
import fitness.model.Workout;

/**
 * This interface represents the behaviors offered by an MVC view for the Fitness Application.
 * The view defines all presentation logic related to displaying fitness information to the user.
 */
public interface FitnessView {
  /**
   * Displays the welcome message to the user.
   */
  void displayWelcomeMessage();

  /**
   * Displays the main menu with selections to the user.
   */
  void displayMainMenu();

  /**
   * Displays the provided result message to the user.
   *
   * @param message the message to display
   */
  void displayResultMessage(String message);

  /**
   * Displays the provided error message to the user.
   *
   * @param message the error message to display
   */
  void displayErrorMessage(String message);

  /**
   * Displays the information of the provided exercise to the user.
   *
   * @param exercise the exercise to display
   */
  void displayExercise(Exercise exercise);

  /**
   * Displays the information of the provided workout to the user.
   *
   * @param workout the workout to display
   */
  void displayWorkout(Workout workout);

  /**
   * Displays the given workout exercise to the user along with its associated number of sets.
   *
   * @param exercise the exercise in the workout
   * @param numSets the number of sets associated with the exercise
   */
  void displayWorkoutExercise(Exercise exercise, Integer numSets);

  /**
   * Displays the information of the provided routine to the user.
   *
   * @param routine the routine to display
   */
  void displayRoutine(Routine routine);

  /**
   * Displays the given routine workout to the user along with its position in the routine and the
   * number of rest days after it.
   *
   * @param workout the workout in the routine
   * @param position the position of the workout in the routine
   * @param numRestDays the number of rest days after the workout
   */
  void displayRoutineWorkout(Workout workout, int position, int numRestDays);

  /**
   * Displays the information of the provided single-exercise log to the user.
   *
   * @param exerciseLog the single-exercise log to display
   */
  void displayExerciseLog(ExerciseLog exerciseLog);

  /**
   * Displays the name of the given muscle group to the user.
   *
   * @param groupName the name of the muscle group
   */
  void displayMuscleGroup(String groupName);

  /**
   * Displays the name of the given muscle to the user.
   *
   * @param muscleName the name of the muscle
   */
  void displayMuscle(String muscleName);

  /**
   * Displays the given equipment details to the user.
   *
   * @param equipmentDetails the details of the piece of equipment
   */
  void displayEquipment(Equipment equipmentDetails);

  /**
   * Displays the information of the provided user object to the user.
   *
   * @param user the details of the user
   */
  void displayUserDetails(User user);

  /**
   * Displays the information of the provided instructor to the user.
   *
   * @param instructor the details of the instructor
   */
  void displayInstructorDetails(Instructor instructor);
}
