package fitness.view;

import fitness.model.Exercise;
import fitness.model.Instructor;
import fitness.model.Routine;
import fitness.model.User;
import fitness.model.Workout;

/**
 * This class implements {@link FitnessView} and represents an MVC view for the Fitness Application.
 * The view handles all presentation logic for displaying application information to the user,
 * receiving input from the controller.
 */
public class ConsoleView implements FitnessView {
  @Override
  public void displayMainMenu() {
    System.out.println("Welcome to the Fitness View!");
    System.out.println("Enter a command below to get started ('quit' to exit):");
    System.out.println();
  }

  @Override
  public void displayResultMessage(String message) {
    System.out.println(message + "\n");
  }

  @Override
  public void displayErrorMessage(String message) {
    System.out.println(message + "\n");
  }

  @Override
  public void displayExercise(Exercise exercise) {
    System.out.println(exercise);
  }

  @Override
  public void displayWorkout(Workout workout) {
    System.out.println(workout);
  }

  @Override
  public void displayWorkoutExercise(Exercise exercise, Integer numSets) {
    System.out.println(exercise + ", " + numSets);
  }

  @Override
  public void displayRoutine(Routine routine) {
    System.out.println(routine);
  }

  @Override
  public void displayRoutineWorkout(Workout workout, int position, int numRestDays) {
    System.out.println(workout + ", " + position + ", " + numRestDays);
  }

  @Override
  public void displayExerciseLog(String exerciseLog) {
    System.out.println(exerciseLog);
  }

  @Override
  public void displayMuscleGroup(String groupName) {
    System.out.println(groupName);
  }

  @Override
  public void displayMuscle(String muscleName) {
    System.out.println(muscleName);
  }

  @Override
  public void displayEquipment(String equipmentDetails) {
    System.out.println(equipmentDetails);
  }

  @Override
  public void displayUserDetails(User user) {
    System.out.println(user);
  }

  @Override
  public void displayInstructorDetails(Instructor instructor) {
    System.out.println(instructor);
  }
}
