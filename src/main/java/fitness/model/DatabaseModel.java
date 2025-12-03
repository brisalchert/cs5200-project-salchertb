package fitness.model;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.List;

/**
 * This class implements {@link FitnessModel} and represents an MVC model for the Fitness
 * Application that uses a MySQL database to store its state information. The methods of this model
 * use database programming objects to interact with the database.
 */
public class DatabaseModel implements FitnessModel {
  private boolean connectionOpen;
  private Connection con;

  /**
   * Constructs a new DatabaseModel object, initializing its internal parameters.
   */
  public DatabaseModel() {
    connectionOpen = false;
  }

  @Override
  public void openConnection(String url, String username, String password)
      throws IllegalStateException, SQLException, ClassNotFoundException {
    if (connectionOpen) {
      throw new IllegalStateException("Cannot open connection -- connection is already open");
    }

    Class.forName("com.mysql.cj.jdbc.Driver");

    con = DriverManager.getConnection(
        url,
        username,
        password
    );

    connectionOpen = true;
  }

  @Override
  public void closeConnection() throws IllegalStateException, SQLException {
    if (!connectionOpen) {
      throw new IllegalStateException("Cannot close connection -- connection is not open");
    }

    con.close();
    connectionOpen = false;
  }

  @Override
  public boolean logIn(String username, String password) {
    return false;
  }

  @Override
  public void signUp(String firstName, String lastName, String username, String password)
      throws IllegalArgumentException {

  }

  @Override
  public int getUserId() throws IllegalStateException {
    return 1;
  }

  @Override
  public void updateUserBodyWeight(Double weight) throws IllegalStateException {

  }

  @Override
  public void updateUserAge(Integer age) throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public void updateUserSex(BiologicalSex bioSex) throws IllegalStateException {

  }

  @Override
  public void createExercise(Exercise exercise) throws IllegalArgumentException {

  }

  @Override
  public void addTargetMuscle(String exerciseName, String muscleName, String muscleGroup)
      throws IllegalArgumentException {

  }

  @Override
  public void removeTargetMuscle(String exerciseName, String muscleName, String muscleGroup)
      throws IllegalArgumentException {

  }

  @Override
  public String logUserExercise(String exerciseName, LocalDate datePerformed, Double weight,
                                Integer reps)
      throws IllegalArgumentException, IllegalStateException {
    return "";
  }

  @Override
  public void createWorkout(Workout workout) throws IllegalArgumentException {

  }

  @Override
  public void deleteWorkout(String workoutName)
      throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public void createRoutine(Routine routine) throws IllegalArgumentException {

  }

  @Override
  public void deleteRoutine(String routineName)
      throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public void addExercise(String exerciseName, String workoutName, Integer numSets)
      throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public void removeExercise(String exerciseName, String workoutName)
      throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public void updateExercise(String exerciseName, String workoutName, Integer numSets)
      throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public void addWorkout(String routineName, int position, String workoutName, int numRestDays)
      throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public void removeWorkout(String routineName, int position)
      throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public void updateWorkout(String routineName, int position, int numRestDays)
      throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public int getNumExercises(String workoutName) throws IllegalArgumentException {
    return 0;
  }

  @Override
  public int getNumMuscles(String muscleGroup) throws IllegalArgumentException {
    String callable = "{? = call get_num_muscles(?)}";

    try {
      CallableStatement getNumMuscles = con.prepareCall(callable);
      getNumMuscles.registerOutParameter(1, Types.INTEGER);
      getNumMuscles.setString(2, muscleGroup);
      getNumMuscles.execute();
      return getNumMuscles.getInt(1);
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public int getNumInstructorWorkouts(String socialMediaName) throws IllegalArgumentException {
    return 0;
  }

  @Override
  public List<Exercise> getAllExercises() {
    return List.of();
  }

  @Override
  public List<String> getAllMuscleGroups() {
    return List.of();
  }

  @Override
  public List<String> getAllMuscles() {
    return List.of();
  }

  @Override
  public List<Workout> getUserWorkouts() throws IllegalStateException {
    return List.of();
  }

  @Override
  public List<Workout> getInstructorWorkouts(String socialMediaName)
      throws IllegalArgumentException {
    return List.of();
  }

  @Override
  public List<Routine> getUserRoutines() throws IllegalStateException {
    return List.of();
  }

  @Override
  public List<Routine> getInstructorRoutines(String socialMediaName)
      throws IllegalArgumentException {
    return List.of();
  }

  @Override
  public List<String> getAllEquipment() {
    return List.of();
  }

  @Override
  public List<String> getUserLogs() throws IllegalStateException {
    return List.of();
  }

  @Override
  public List<Workout> getRoutineWorkouts(String routineName)
      throws IllegalArgumentException, IllegalStateException {
    return List.of();
  }

  @Override
  public List<Exercise> getWorkoutExercises(String workoutName)
      throws IllegalArgumentException, IllegalStateException {
    return List.of();
  }

  @Override
  public String getUserPr(String exerciseName)
      throws IllegalArgumentException, IllegalStateException {
    return "";
  }

  @Override
  public List<Workout> getWorkoutsForGroup(String muscleGroup) throws IllegalArgumentException {
    return List.of();
  }

  @Override
  public List<Routine> getRoutinesWithExercise(String exerciseName)
      throws IllegalArgumentException {
    return List.of();
  }

  @Override
  public List<String> getWorkoutMuscles(String workoutName)
      throws IllegalArgumentException, IllegalStateException {
    return List.of();
  }

  @Override
  public List<String> getRoutineMuscles(String routineName)
      throws IllegalArgumentException, IllegalStateException {
    return List.of();
  }

  @Override
  public List<String> getMuscleAliases(String muscleName, String muscleGroup)
      throws IllegalArgumentException {
    return List.of();
  }

  @Override
  public User getUserDetails() throws IllegalStateException {
    return User.getBuilder()
        .firstName("first")
        .lastName("last")
        .username("username")
        .build();
  }

  @Override
  public Instructor getInstructorDetails(String socialMediaName) throws IllegalArgumentException {
    return null;
  }

  @Override
  public List<Instructor> getAllInstructors() {
    return List.of();
  }
}
