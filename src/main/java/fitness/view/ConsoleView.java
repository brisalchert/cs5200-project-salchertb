package fitness.view;

import fitness.model.Equipment;
import fitness.model.Exercise;
import fitness.model.ExerciseLog;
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
  public void displayWelcomeMessage() {
    System.out.println("Welcome to the Fitness Tracker!");
  }

  @Override
  public void displayMainMenu() {
    System.out.println(
        "-".repeat(120) + "\n"
            + "Type \"help\" followed by one of the following categories for available commands:\n"
            + "- \"equipment\": Commands related to exercise equipment\n"
            + "- \"exercise\": Commands related to exercises\n"
            + "- \"instructor\": Commands related to fitness instructors\n"
            + "- \"muscle\": Commands related to muscles\n"
            + "- \"routine\": Commands related to workout routines\n"
            + "- \"user\": Commands related to user account\n"
            + "- \"workout\": Commands related to workouts\n"
            + "\nEnter the \"log in\" command with valid credentials for full access to all "
            + "commands\n"
            + "Enter the \"sign up\" command with new credentials to create an account\n"
            + "\nThis menu can be displayed at any time by entering \"menu\"\n"
            + "-".repeat(120) + "\n"
            + "Enter a command below to get started ('quit' to exit):"
    );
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
    String result = "Exercise Name: " + exercise.name + "\n"
        + "\t" + "Difficulty: " + exercise.difficulty + "\n"
        + "\t" + "Description: " + exercise.description + "\n"
        + "\t" + "Equipment: " + exercise.equipmentName + "\n";

    System.out.println(result);
  }

  @Override
  public void displayWorkout(Workout workout) {
    String result = "Workout Name: " + workout.name + "\n"
        + "\t" + "Creator ID: " + workout.creatorId + "\n"
        + "\t" + "Type: " + workout.workoutType + "\n"
        + "\t" + "Duration: " + workout.duration + " minutes\n"
        + "\t" + "Description: " + workout.description + "\n";

    System.out.println(result);
  }

  @Override
  public void displayWorkoutExercise(Exercise exercise, Integer numSets) {
    String result = "Exercise Name: " + exercise.name + "\n"
        + "\t" + "Difficulty: " + exercise.difficulty + "\n"
        + "\t" + "Description: " + exercise.description + "\n"
        + "\t" + "Equipment: " + exercise.equipmentName + "\n"
        + "\t" + "Sets: " + numSets + "\n";

    System.out.println(result);
  }

  @Override
  public void displayRoutine(Routine routine) {
    String result = "Routine Name: " + routine.name + "\n"
        + "\t" + "Creator ID: " + routine.creatorId + "\n"
        + "\t" + "Involvement Level: " + routine.involvementLevel + "\n"
        + "\t" + "Description: " + routine.description + "\n";

    System.out.println(result);
  }

  @Override
  public void displayRoutineWorkout(Workout workout, int position, int numRestDays) {
    String result = "Workout Name: " + workout.name + "\n"
        + "\t" + "Creator ID: " + workout.creatorId + "\n"
        + "\t" + "Routine Position: " + position + "\n"
        + "\t" + "Type: " + workout.workoutType + "\n"
        + "\t" + "Duration: " + workout.duration + " minutes\n"
        + "\t" + "Description: " + workout.description + "\n"
        + "\t" + "Rest Days: " + numRestDays + "\n";

    System.out.println(result);
  }

  @Override
  public void displayExerciseLog(ExerciseLog exerciseLog) {
    String result = "Exercise Name: " + exerciseLog.name + "\n"
        + "\t" + "Date Performed: " + exerciseLog.date + "\n"
        + "\t" + "Weight Lifted: " + exerciseLog.weight + "\n"
        + "\t" + "Reps Performed: " + exerciseLog.reps + "\n";

    System.out.println(result);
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
  public void displayEquipment(Equipment equipmentDetails) {
    String result = "Equipment Name: " + equipmentDetails.name + "\n"
        + "\t" + "Minimum Weight: " + equipmentDetails.minWeight + "\n"
        + "\t" + "Maximum Weight: " + equipmentDetails.maxWeight + "\n"
        + "\t" + "Usage Instructions: " + equipmentDetails.instructions + "\n";

    System.out.println(result);
  }

  @Override
  public void displayUserDetails(User user) {
    String result = "Username: " + user.username + "\n"
        + "\t" + "First Name: " + user.firstName + "\n"
        + "\t" + "Last Name: " + user.lastName + "\n"
        + "\t" + "Body Weight: " + user.bodyWeight + "\n"
        + "\t" + "Age: " + user.age + "\n"
        + "\t" + "Biological Sex: " + user.sex + "\n";

    System.out.println(result);
  }

  @Override
  public void displayInstructorDetails(Instructor instructor) {
    String result = "Social Media Name: " + instructor.socialMediaName + "\n"
        + "\t" + "First Name: " + instructor.firstName + "\n"
        + "\t" + "Last Name: " + instructor.lastName + "\n"
        + "\t" + "YouTube URL: " + instructor.youtubeUrl + "\n"
        + "\t" + "Bio: " + instructor.bio + "\n";

    System.out.println(result);
  }
}
