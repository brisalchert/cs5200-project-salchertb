package fitness.model;

import java.sql.SQLException;
import java.util.List;

/**
 * This interface represents the behaviors offered by an MVC model for the Fitness Application.
 * The model defines the available interactions with the MySQL database.
 */
public interface FitnessModel {
  /**
   * Opens the connection to the Fitness Application's database. Throws an
   * {@link IllegalStateException} if the connection is already open. Throws a {@link SQLException}
   * if the database parameters are invalid. Throws a {@link ClassNotFoundException} if the MySQL
   * database driver cannot be found.
   *
   * @param url the database url
   * @param username the username for logging into the database
   * @param password the password for logging into the database
   * @throws IllegalStateException if the connection is already open
   * @throws SQLException if the connection parameters are invalid
   * @throws ClassNotFoundException if there is an error loading the database driver
   */
  void openConnection(String url, String username, String password)
      throws IllegalStateException, SQLException, ClassNotFoundException;

  /**
   * Closes the connection to the Fitness Application's database. Throws an
   * {@link IllegalStateException} if the connection is not open. Throws a {@link SQLException} if
   * there is an error accessing the database.
   *
   * @throws IllegalStateException if the connection is not open
   * @throws SQLException if there is a database access error
   */
  void closeConnection() throws IllegalStateException, SQLException;

  /**
   * Attempts to log in as an existing user with the provided username and password, returning
   * true if successful.
   *
   * @param username the username for the existing user
   * @param password the password for the existing user
   * @return true if the login was successful, false otherwise
   */
  boolean logIn(String username, String password);

  /**
   * Signs up a new user account with the given account information. Throws an
   * {@link IllegalArgumentException} if the provided username is already in use.
   *
   * @param firstName the first name of the new user
   * @param lastName  the last name of the new user
   * @param username  the username for the new user
   * @param password  the password for the new user
   * @throws IllegalArgumentException if the provided username is already in use
   */
  void signUp(String firstName, String lastName, String username, String password)
      throws IllegalArgumentException;

  /**
   * Gets the ID associated with the currently logged-in user. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @return the ID of the currently logged-in user
   * @throws IllegalStateException if there is no user logged in.
   */
  int getUserId() throws IllegalStateException;

  /**
   * Updates the body weight associated with the currently logged-in user. Throws an
   * {@link IllegalArgumentException} if the provided body weight is invalid. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @param weight the body weight to record for the user
   * @throws IllegalArgumentException if the provided body weight is invalid
   * @throws IllegalStateException if there is no user logged in.
   */
  void updateUserBodyWeight(Double weight) throws IllegalArgumentException, IllegalStateException;

  /**
   * Updates the age associated with the currently logged-in user. Throws an
   * {@link IllegalArgumentException} if the provided age is lower than the minimum requirement of
   * 13. Throws an {@link IllegalStateException} if there is no user logged in.
   *
   * @param age the age to record for the user
   * @throws IllegalArgumentException if the age is invalid
   * @throws IllegalStateException    if there is no user logged in
   */
  void updateUserAge(Integer age) throws IllegalArgumentException, IllegalStateException;

  /**
   * Updates the biological sex associated with the currently logged-in user. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @param bioSex the biological sex to record for the user
   * @throws IllegalStateException if there is no user logged in
   */
  void updateUserSex(BiologicalSex bioSex) throws IllegalStateException;

  /**
   * Creates a new exercise with the given information. Throws an {@link IllegalArgumentException}
   * if the given exercise already exists.
   *
   * @param exercise the exercise to create
   * @throws IllegalArgumentException if the exercise already exists
   */
  void createExercise(Exercise exercise) throws IllegalArgumentException;

  /**
   * Adds a new target muscle for the given exercise. Throws an {@link IllegalArgumentException}
   * if the exercise or muscle does not exist, or if the muscle is already targeted by this
   * exercise.
   *
   * @param exerciseName the name of the exercise
   * @param muscleName   the name of the muscle
   * @param muscleGroup  the name of the muscle group the muscle belongs to
   * @throws IllegalArgumentException if the input parameters are invalid for adding a target muscle
   */
  void addTargetMuscle(String exerciseName, String muscleName, String muscleGroup)
      throws IllegalArgumentException;

  /**
   * Removes a target muscle for the given exercise. Throws an {@link IllegalArgumentException}
   * if the exercise or muscle does not exist, or if the muscle is not targeted by this exercise.
   *
   * @param exerciseName the name of the exercise
   * @param muscleName   the name of the muscle
   * @param muscleGroup  the name of the muscle group the muscle belongs to
   * @throws IllegalArgumentException if the input parameters are invalid for removing
   *                                  a target muscle
   */
  void removeTargetMuscle(String exerciseName, String muscleName, String muscleGroup)
      throws IllegalArgumentException;

  /**
   * Logs a performance of a particular exercise for the currently logged-in user. If a performance
   * of this exercise already exists for this user on the given date, it is overridden. The weight
   * and reps parameters may be null to indicate the exercise does not use weights or involve
   * repetitions. Throws an {@link IllegalArgumentException} if the exercise does not exist, the
   * date is in the future, or the weights or reps are invalid. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @param log the exercise log details
   * @return a string indicating whether a previous performance was overridden or not
   * @throws IllegalArgumentException if the input parameters are invalid for logging an exercise
   * @throws IllegalStateException    if there is no user logged in
   */
  String logUserExercise(ExerciseLog log) throws IllegalArgumentException, IllegalStateException;

  /**
   * Creates a new workout with the given information. Throws an {@link IllegalArgumentException}
   * if the workout with the provided name already exists. Throws an {@link IllegalStateException}
   * if there is no user logged in.
   *
   * @param workout the workout to create
   * @throws IllegalArgumentException if the workout already exists
   * @throws IllegalStateException    if there is no user logged in
   */
  void createWorkout(Workout workout) throws IllegalArgumentException, IllegalStateException;

  /**
   * Deletes the workout with the given name, assuming the creator is the currently logged-in user.
   * Throws an {@link IllegalArgumentException} if the workout with the given name does not exist
   * for this creator. Throws an {@link IllegalStateException} if there is no user logged in.
   *
   * @param workoutName the name of the workout to remove
   * @throws IllegalArgumentException if the workout does not exist
   * @throws IllegalStateException    if there is no user logged in
   */
  void deleteWorkout(String workoutName) throws IllegalArgumentException, IllegalStateException;

  /**
   * Creates a new routine with the given information. Throws an {@link IllegalArgumentException}
   * if the routine with the provided details already exists. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @param routine the routine to create
   * @throws IllegalArgumentException if the routine already exists
   * @throws IllegalStateException    if there is no user logged in
   */
  void createRoutine(Routine routine) throws IllegalArgumentException, IllegalStateException;

  /**
   * Deletes the routine with the given name, assuming the creator is the currently logged-in user.
   * Throws an {@link IllegalArgumentException} if the routine with the given name does not exist
   * for this creator. Throws an {@link IllegalStateException} if there is no user logged in.
   *
   * @param routineName the name of the routine to remove
   * @throws IllegalArgumentException if the routine does not exist
   * @throws IllegalStateException    if there is no user logged in
   */
  void deleteRoutine(String routineName) throws IllegalArgumentException, IllegalStateException;

  /**
   * Adds the given exercise to the given workout with the provided number of sets. The workout is
   * assumed to be created by the currently logged-in user. The number of sets may be null for
   * exercises that do not involve sets. Throws an {@link IllegalArgumentException} if the exercise
   * or workout does not exist, or if the number of sets is invalid. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @param exerciseName the name of the exercise to add
   * @param workoutName  the name of the workout to add the exercise to
   * @param numSets      the number of sets to perform the exercise, or null
   * @throws IllegalArgumentException if the input parameters are invalid for adding an exercise
   * @throws IllegalStateException    if there is no user logged in
   */
  void addExercise(String exerciseName, String workoutName, Integer numSets)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Removes the given exercise from the given workout. The workout is assumed to be created by the
   * currently logged-in user. Throws an {@link IllegalArgumentException} if the exercise does not
   * exist within the workout. Throws an {@link IllegalStateException} if there is no user logged
   * in.
   *
   * @param exerciseName the name of the exercise to remove
   * @param workoutName  the name of the workout
   * @throws IllegalArgumentException if the exercise does not exist in the workout
   * @throws IllegalStateException    if there is no user logged in
   */
  void removeExercise(String exerciseName, String workoutName)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Updates the number of sets for the given exercise within the given workout. The workout is
   * assumed to be created by the currently logged-in user. Throws an
   * {@link IllegalArgumentException} if the exercise or workout does not exist, or if the number
   * of sets is invalid. Throws an {@link IllegalStateException} if there is no user logged in.
   *
   * @param exerciseName the name of the exercise to update
   * @param workoutName  the name of the workout
   * @param numSets      the number of sets to perform the exercise, or null
   * @throws IllegalArgumentException if the input parameters are invalid for updating an exercise
   * @throws IllegalStateException    if there is no user logged in
   */
  void updateExercise(String exerciseName, String workoutName, Integer numSets)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Adds the given workout to the given routine at the specified position with the given number
   * of rest days. The creator of the workout and routine is assumed to be the currently logged-in
   * user. Throws an {@link IllegalArgumentException} if the routine does not exist, the workout
   * does not exist, or the position or number of rest days is invalid. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @param routineName the name of the routine to add the workout to
   * @param position    the position in the routine for the new workout, starting at 1
   * @param workoutName the name of the workout to add
   * @param numRestDays the number of rest days after this workout
   * @throws IllegalArgumentException if the input parameters are invalid for adding a workout
   * @throws IllegalStateException    if there is no user logged in
   */
  void addWorkout(String routineName, int position, String workoutName, int numRestDays)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Removes the given workout located at the specified position in the given routine. The creator
   * of the workout and routine is assumed to be the currently logged-in user. Throws an
   * {@link IllegalArgumentException} if the routine does not exist, or there is no workout in the
   * routine at the given position. Throws an {@link IllegalStateException} if there is no user
   * logged in.
   *
   * @param routineName the name of the routine
   * @param position    the position of the workout to remove, starting at 1
   * @throws IllegalArgumentException if the input parameters are invalid for removing a workout
   * @throws IllegalStateException    if there is no user logged in
   */
  void removeWorkout(String routineName, int position)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Updates the number of rest days after the given workout in the given routine. The creator of
   * the workout and routine is assumed to be the currently logged-in user. Throws an
   * {@link IllegalArgumentException} if the routine does not exist, there is no workout at the
   * specified position, or the number of rest days is invalid. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @param routineName the name of the routine
   * @param position    the position of the workout to update, starting at 1
   * @param numRestDays the new number of rest days after the workout
   * @throws IllegalArgumentException if the input parameters are invalid for updating a workout
   * @throws IllegalStateException    if there is no user logged in
   */
  void updateWorkout(String routineName, int position, int numRestDays)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Returns the number of exercises in the given workout. Throws an
   * {@link IllegalArgumentException} if the given workout does not exist.
   *
   * @param workoutName the name of the workout
   * @return the number of exercises in the workout
   * @throws IllegalArgumentException if the workout does not exist
   */
  int getNumExercises(String workoutName) throws IllegalArgumentException;

  /**
   * Returns the number of muscles in the given muscle group. Throws an
   * {@link IllegalArgumentException} if the given muscle group does not exist.
   *
   * @param muscleGroup the muscle group to count the muscles of
   * @return the number of muscles in the muscle group
   * @throws IllegalArgumentException if the muscle group does not exist
   */
  int getNumMuscles(String muscleGroup) throws IllegalArgumentException;

  /**
   * Returns the number of workouts for the fitness instructor with the given social media name.
   * Throws an {@link IllegalArgumentException} if there is no instructor with the given name.
   *
   * @param socialMediaName the social media name of the instructor
   * @return the number of workouts by the instructor
   * @throws IllegalArgumentException if the specified instructor does not exist
   */
  int getNumInstructorWorkouts(String socialMediaName) throws IllegalArgumentException;

  /**
   * Returns a list of all exercises currently stored by the Fitness Application. Each list item
   * contains a string representation of the exercise information.
   *
   * @return the list of all exercises
   */
  List<Exercise> getAllExercises();

  /**
   * Returns a list of all muscle groups currently represented in the Fitness Application.
   *
   * @return the list of all muscle groups
   */
  List<String> getAllMuscleGroups();

  /**
   * Returns a list of all muscles currently represented in the Fitness Application.
   *
   * @return the list of all muscles
   */
  List<String> getAllMuscles();

  /**
   * Returns a list of all workouts by the currently logged-in user. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @return the list of all workouts by the user
   * @throws IllegalStateException if there is no user logged in
   */
  List<Workout> getUserWorkouts() throws IllegalStateException;

  /**
   * Returns a list of all workouts by the specified fitness instructor. Throws an
   * {@link IllegalArgumentException} if there is no instructor with the given social media name.
   *
   * @param socialMediaName the social media name of the instructor
   * @return the list of all workouts by the instructor
   * @throws IllegalArgumentException if the instructor does not exist
   */
  List<Workout> getInstructorWorkouts(String socialMediaName) throws IllegalArgumentException;

  /**
   * Returns a list of all routines by the currently logged-in user. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @return the list of all routines by the user
   * @throws IllegalStateException if there is no user logged in
   */
  List<Routine> getUserRoutines() throws IllegalStateException;

  /**
   * Returns a list of all routines by the specified fitness instructor. Throws an
   * {@link IllegalArgumentException} if there is no instructor with the given social media name.
   *
   * @param socialMediaName the social media name of the instructor
   * @return the list of all routines by the instructor
   * @throws IllegalArgumentException if the instructor does not exist
   */
  List<Routine> getInstructorRoutines(String socialMediaName) throws IllegalArgumentException;

  /**
   * Returns a list of all exercise equipment represented by the Fitness Application.
   *
   * @return the list of all exercise equipment
   */
  List<Equipment> getAllEquipment();

  /**
   * Gets a list of all logged exercise performances for the currently logged-in user. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @return the list of all logged exercise performances.
   * @throws IllegalStateException if there is no user logged in.
   */
  List<ExerciseLog> getUserLogs() throws IllegalStateException;

  /**
   * Returns a list of all workouts in the given routine. The creator of the routine is assumed
   * to be the currently logged-in user. Throws an {@link IllegalArgumentException} if the routine
   * does not exist. Throws an {@link IllegalStateException} if there is no user logged in.
   *
   * @param routineName the name of the routine
   * @return the list of all workouts in the routine
   * @throws IllegalArgumentException if the routine does not exist
   * @throws IllegalStateException    if there is no user logged in
   */
  List<Workout> getRoutineWorkouts(String routineName)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Returns a list of all exercises in the given workout. The creator of the workout is assumed to
   * be the currently logged-in user. Throws an {@link IllegalArgumentException} if the workout
   * does not exist. Throws an {@link IllegalStateException} if there is no user logged in.
   *
   * @param workoutName the name of the workout
   * @return the list of all exercises in the workout
   * @throws IllegalArgumentException if the workout does not exist
   * @throws IllegalStateException    if there is no user logged in
   */
  List<Exercise> getWorkoutExercises(String workoutName)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Returns an exercise log with the user's personal record (PR) for the given exercise,
   * where the PR is assumed to be the exercise performance with the highest weight lifted. Throws
   * an {@link IllegalArgumentException} if the exercise does not exist. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @param exerciseName the name of the exercise
   * @return the exercise log with the highest weight
   * @throws IllegalArgumentException if the exercise does not exist
   * @throws IllegalStateException    if there is no user logged in
   */
  ExerciseLog getUserPr(String exerciseName) throws IllegalArgumentException, IllegalStateException;

  /**
   * Returns a list of all workouts that involve the given muscle group. Throws an
   * {@link IllegalArgumentException} if the muscle group does not exist.
   *
   * @param muscleGroup the muscle group to get workouts for
   * @return the list of all workouts involving the muscle group
   * @throws IllegalArgumentException if the muscle group does not exist
   */
  List<Workout> getWorkoutsForGroup(String muscleGroup) throws IllegalArgumentException;

  /**
   * Returns a list of all routines that include a particular exercise. Throws an
   * {@link IllegalArgumentException} if the exercise does not exist.
   *
   * @param exerciseName the name of the exercise
   * @return the list of all routines involving the exercise
   * @throws IllegalArgumentException if the exercise does not exist
   */
  List<Routine> getRoutinesWithExercise(String exerciseName) throws IllegalArgumentException;

  /**
   * Returns a list of all muscles involved in the specified workout. The creator of the workout is
   * assumed to be the currently logged-in user. Throws an {@link IllegalArgumentException} if the
   * workout does not exist. Throws an {@link IllegalStateException} if there is no user logged in.
   *
   * @param workoutName the name of the workout
   * @return the list of all muscles involved in the workout
   * @throws IllegalArgumentException if the workout does not exist
   * @throws IllegalStateException    if there is no user logged in
   */
  List<String> getWorkoutMuscles(String workoutName)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Returns a list of all muscles involved in the specified routine. The creator of the routine is
   * assumed to be the currently logged-in user. Throws an {@link IllegalArgumentException} if the
   * routine does not exist. Throws an {@link IllegalStateException} if there is no user logged in.
   *
   * @param routineName the name of the routine
   * @return the list of all muscles involved in the routine
   * @throws IllegalArgumentException if the routine does not exist
   * @throws IllegalStateException    if there is no user logged in
   */
  List<String> getRoutineMuscles(String routineName)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Returns a list of all stored aliases for the given muscle. Throws an
   * {@link IllegalArgumentException} if the muscle with the given name and group name does not
   * exist.
   *
   * @param muscleName  the name of the muscle
   * @param muscleGroup the name of the muscle group
   * @return the list of aliases for the muscle
   * @throws IllegalArgumentException if the muscle does not exist
   */
  List<String> getMuscleAliases(String muscleName, String muscleGroup)
      throws IllegalArgumentException;

  /**
   * Returns a User object with the details for the currently logged-in user. Throws an
   * {@link IllegalStateException} if there is no user logged in.
   *
   * @return the User object with the user details
   * @throws IllegalStateException if there is no user logged in
   */
  User getUserDetails() throws IllegalStateException;

  /**
   * Returns an Instructor object with the details of the instructor with the given social media
   * name. Throws an {@link IllegalArgumentException} if there is no instructor with the provided
   * social media name.
   *
   * @param socialMediaName the social media name of the instructor to get the details of
   * @return the Instructor object with the instructor details
   * @throws IllegalArgumentException if the instructor does not exist
   */
  Instructor getInstructorDetails(String socialMediaName) throws IllegalArgumentException;

  /**
   * Returns a list of all instructors represented in the Fitness Application.
   *
   * @return the list of all instructors
   */
  List<Instructor> getAllInstructors();
}
