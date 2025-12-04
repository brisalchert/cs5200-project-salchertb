package fitness.model;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * This class implements {@link FitnessModel} and represents an MVC model for the Fitness
 * Application that uses a MySQL database to store its state information. The methods of this model
 * use database programming objects to interact with the database.
 */
public class DatabaseModel implements FitnessModel {
  private boolean connectionOpen;
  private boolean loggedIn;
  private Connection con;
  private String username;

  /**
   * Constructs a new DatabaseModel object, initializing its internal parameters.
   */
  public DatabaseModel() {
    connectionOpen = false;
    loggedIn = false;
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
    String callable = "{? = call check_user_credentials(?, ?)}";
    boolean result;

    try {
      CallableStatement checkCredentials = con.prepareCall(callable);
      checkCredentials.registerOutParameter(1, Types.BOOLEAN);
      checkCredentials.setString(2, username);
      checkCredentials.setString(3, password);
      checkCredentials.execute();
      result = checkCredentials.getBoolean(1);
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    loggedIn = result;

    if (result) {
      this.username = username;
    } else {
      this.username = null;
    }

    return result;
  }

  @Override
  public void signUp(String firstName, String lastName, String username, String password)
      throws IllegalArgumentException {
    String callable = "{call create_user(?, ?, ?, ?)}";

    try {
      CallableStatement createUser = con.prepareCall(callable);
      createUser.setString(1, firstName);
      createUser.setString(2, lastName);
      createUser.setString(3, username);
      createUser.setString(4, password);
      createUser.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public int getUserId() throws IllegalStateException {
    checkLoggedIn();

    String callable = "{? = call get_user_id(?)}";
    int id;

    try {
      CallableStatement getUserId = con.prepareCall(callable);
      getUserId.registerOutParameter(1, Types.INTEGER);
      getUserId.setString(2, username);
      getUserId.execute();

      id = getUserId.getInt(1);
    } catch (SQLException e) {
      throw new IllegalStateException(e.getMessage());
    }

    return id;
  }

  @Override
  public void updateUserBodyWeight(Double weight)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call update_user_body_weight(?, ?)}";

    try {
      CallableStatement updateBodyWeight = con.prepareCall(callable);
      updateBodyWeight.setString(1, username);

      if (weight != null) {
        updateBodyWeight.setDouble(2, weight);
      } else {
        updateBodyWeight.setNull(2, Types.DOUBLE);
      }

      updateBodyWeight.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void updateUserAge(Integer age) throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call update_user_age(?, ?)}";

    try {
      CallableStatement updateAge = con.prepareCall(callable);
      updateAge.setString(1, username);

      if (age != null) {
        updateAge.setInt(2, age);
      } else {
        updateAge.setNull(2, Types.INTEGER);
      }

      updateAge.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void updateUserSex(BiologicalSex bioSex) throws IllegalStateException {
    checkLoggedIn();

    String callable = "{call update_user_sex(?, ?)}";

    try {
      CallableStatement updateSex = con.prepareCall(callable);
      updateSex.setString(1, username);

      if (bioSex != null) {
        updateSex.setString(2, bioSex.toString());
      } else {
        updateSex.setNull(2, Types.VARCHAR);
      }

      updateSex.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void createExercise(Exercise exercise) throws IllegalArgumentException {
    String callable = "{call create_exercise(?, ?, ?, ?)}";

    try {
      CallableStatement createExercise = con.prepareCall(callable);
      createExercise.setString(1, exercise.name);
      createExercise.setString(2, exercise.difficulty.toString());
      createExercise.setString(3, exercise.description);

      if (exercise.equipmentName != null) {
        createExercise.setString(4, exercise.equipmentName);
      } else {
        createExercise.setNull(4, Types.VARCHAR);
      }

      createExercise.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void addTargetMuscle(String exerciseName, String muscleName, String muscleGroup)
      throws IllegalArgumentException {
    String callable = "{call add_target_muscle(?, ?, ?)}";

    modifyTargetMuscles(callable, exerciseName, muscleName, muscleGroup);
  }

  @Override
  public void removeTargetMuscle(String exerciseName, String muscleName, String muscleGroup)
      throws IllegalArgumentException {
    String callable = "{call remove_target_muscle(?, ?, ?)}";

    modifyTargetMuscles(callable, exerciseName, muscleName, muscleGroup);
  }

  @Override
  public String logUserExercise(ExerciseLog log)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call log_user_exercise(?, ?, ?, ?, ?, ?)}";
    String result;

    try {
      CallableStatement logExercise = con.prepareCall(callable);
      logExercise.registerOutParameter(6, Types.VARCHAR);
      logExercise.setString(1, username);
      logExercise.setString(2, log.name);
      logExercise.setDate(3, Date.valueOf(log.date));

      if (log.weight != null) {
        logExercise.setDouble(4, log.weight);
      } else {
        logExercise.setNull(4, Types.DOUBLE);
      }

      if (log.reps != null) {
        logExercise.setInt(5, log.reps);
      } else {
        logExercise.setNull(5, Types.INTEGER);
      }

      logExercise.execute();

      result = logExercise.getString(6);
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return result;
  }

  @Override
  public void createWorkout(Workout workout)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call create_workout(?, ?, ?, ?, ?)}";

    try {
      CallableStatement createWorkout = con.prepareCall(callable);
      createWorkout.setString(1, workout.name);
      createWorkout.setInt(2, getUserId());
      createWorkout.setString(3, workout.workoutType.toString());
      createWorkout.setDouble(4, workout.duration);
      createWorkout.setString(5, workout.description);
      createWorkout.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void deleteWorkout(String workoutName)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call delete_workout(?, ?)}";

    try {
      CallableStatement deleteWorkout = con.prepareCall(callable);
      deleteWorkout.setString(1, workoutName);
      deleteWorkout.setInt(2, getUserId());
      deleteWorkout.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void createRoutine(Routine routine)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call create_routine(?, ?, ?, ?)}";

    try {
      CallableStatement createRoutine = con.prepareCall(callable);
      createRoutine.setString(1, routine.name);
      createRoutine.setInt(2, getUserId());
      createRoutine.setString(3, routine.involvementLevel.toString());
      createRoutine.setString(4, routine.description);
      createRoutine.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void deleteRoutine(String routineName)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call delete_routine(?, ?)}";

    try {
      CallableStatement deleteRoutine = con.prepareCall(callable);
      deleteRoutine.setString(1, routineName);
      deleteRoutine.setInt(2, getUserId());
      deleteRoutine.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void addExercise(String exerciseName, String workoutName, Integer numSets)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call add_exercise_to_workout(?, ?, ?, ?)}";

    addUpdateExercise(callable, exerciseName, workoutName, numSets);
  }

  @Override
  public void removeExercise(String exerciseName, String workoutName)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call remove_exercise_from_workout(?, ?, ?)}";

    try {
      CallableStatement removeExercise = con.prepareCall(callable);
      removeExercise.setString(1, exerciseName);
      removeExercise.setString(2, workoutName);
      removeExercise.setInt(3, getUserId());
      removeExercise.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void updateExercise(String exerciseName, String workoutName, Integer numSets)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call update_exercise_sets(?, ?, ?, ?)}";

    addUpdateExercise(callable, exerciseName, workoutName, numSets);
  }

  @Override
  public void addWorkout(String routineName, int position, String workoutName, int numRestDays)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call add_workout_to_routine(?, ?, ?, ?, ?, ?)}";

    try {
      CallableStatement addWorkout = con.prepareCall(callable);
      addWorkout.setString(1, routineName);
      addWorkout.setInt(2, getUserId());
      addWorkout.setInt(3, position);
      addWorkout.setString(4, workoutName);
      addWorkout.setInt(5, getUserId());
      addWorkout.setInt(6, numRestDays);
      addWorkout.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void removeWorkout(String routineName, int position)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call remove_workout_from_routine(?, ?, ?)}";

    try {
      CallableStatement removeWorkout = con.prepareCall(callable);
      removeWorkout.setString(1, routineName);
      removeWorkout.setInt(2, getUserId());
      removeWorkout.setInt(3, position);
      removeWorkout.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public void updateWorkout(String routineName, int position, int numRestDays)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call update_workout_rest_days(?, ?, ?, ?)}";

    try {
      CallableStatement updateWorkout = con.prepareCall(callable);
      updateWorkout.setString(1, routineName);
      updateWorkout.setInt(2, getUserId());
      updateWorkout.setInt(3, position);
      updateWorkout.setInt(4, numRestDays);
      updateWorkout.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public int getNumExercises(String workoutName) throws IllegalArgumentException {
    String callable = "{? = call get_num_exercises(?, ?)}";

    try {
      CallableStatement getNumExercises = con.prepareCall(callable);
      getNumExercises.registerOutParameter(1, Types.INTEGER);
      getNumExercises.setString(2, workoutName);
      getNumExercises.setInt(3, getUserId());
      getNumExercises.execute();

      return getNumExercises.getInt(1);
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public int getNumMuscles(String muscleGroup) throws IllegalArgumentException {
    String callable = "{? = call get_num_muscles(?)}";

    return getIntResult(callable, muscleGroup);
  }

  @Override
  public int getNumInstructorWorkouts(String socialMediaName) throws IllegalArgumentException {
    String callable = "{? = call get_num_workouts_instructor(?)}";

    return getIntResult(callable, socialMediaName);
  }

  @Override
  public List<Exercise> getAllExercises() {
    String callable = "{call get_all_exercises()}";
    List<Exercise> exercises;

    try {
      CallableStatement getAllExercises = con.prepareCall(callable);
      getAllExercises.execute();
      ResultSet resultSet = getAllExercises.getResultSet();

      exercises = getExerciseResultList(resultSet);
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return exercises;
  }

  @Override
  public List<String> getAllMuscleGroups() {
    String callable = "{call get_all_muscle_groups()}";

    return getStringListFirstResultColumn(callable);
  }

  @Override
  public List<String> getAllMuscles() {
    String callable = "{call get_all_muscles()}";

    return getStringListFirstResultColumn(callable);
  }

  @Override
  public List<Workout> getUserWorkouts() throws IllegalStateException {
    checkLoggedIn();

    String callable = "{call get_user_workouts(?)}";

    return getCreatorWorkouts(callable, username);
  }

  @Override
  public List<Workout> getInstructorWorkouts(String socialMediaName)
      throws IllegalArgumentException {
    String callable = "{call get_instructor_workouts(?)}";

    return getCreatorWorkouts(callable, socialMediaName);
  }

  @Override
  public List<Routine> getUserRoutines() throws IllegalStateException {
    checkLoggedIn();

    String callable = "{call get_user_routines(?)}";

    return getCreatorRoutines(callable, username);
  }

  @Override
  public List<Routine> getInstructorRoutines(String socialMediaName)
      throws IllegalArgumentException {
    String callable = "{call get_instructor_routines(?)}";

    return getCreatorRoutines(callable, socialMediaName);
  }

  @Override
  public List<Equipment> getAllEquipment() {
    String callable = "{call get_all_equipment()}";
    List<Equipment> equipment = new ArrayList<>();

    try {
      CallableStatement getAllEquipment = con.prepareCall(callable);
      getAllEquipment.execute();
      ResultSet resultSet = getAllEquipment.getResultSet();

      while (resultSet.next()) {
        Equipment equip = Equipment.getBuilder()
            .name(resultSet.getString(2))
            .minWeight(resultSet.getDouble(3))
            .maxWeight(resultSet.getDouble(4))
            .instructions(resultSet.getString(5))
            .build();
        equipment.add(equip);
      }
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return equipment;
  }

  @Override
  public List<ExerciseLog> getUserLogs() throws IllegalStateException {
    checkLoggedIn();

    String callable = "{call get_user_logs(?)}";
    List<ExerciseLog> logs = new ArrayList<>();

    try {
      CallableStatement getLogs = con.prepareCall(callable);
      getLogs.setString(1, username);
      getLogs.execute();
      ResultSet resultSet = getLogs.getResultSet();

      while (resultSet.next()) {
        logs.add(buildExerciseLog(resultSet));
      }
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return logs;
  }

  @Override
  public List<Workout> getRoutineWorkouts(String routineName)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call get_routine_workouts(?, ?)}";
    List<Workout> workouts;

    try {
      CallableStatement getRoutineWorkouts = con.prepareCall(callable);
      getRoutineWorkouts.setString(1, routineName);
      getRoutineWorkouts.setInt(2, getUserId());
      getRoutineWorkouts.execute();

      workouts = getWorkoutResultList(getRoutineWorkouts.getResultSet());
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return workouts;
  }

  @Override
  public List<Exercise> getWorkoutExercises(String workoutName)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call get_workout_exercises(?, ?)}";
    List<Exercise> exercises;

    try {
      CallableStatement getWorkoutExercises = con.prepareCall(callable);
      getWorkoutExercises.setString(1, workoutName);
      getWorkoutExercises.setInt(2, getUserId());
      getWorkoutExercises.execute();

      exercises = getExerciseResultList(getWorkoutExercises.getResultSet());
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return exercises;
  }

  @Override
  public ExerciseLog getUserPr(String exerciseName)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call get_user_pr(?, ?)}";

    try {
      CallableStatement getUserPr = con.prepareCall(callable);
      getUserPr.setString(1, username);
      getUserPr.setString(2, exerciseName);
      getUserPr.execute();
      ResultSet resultSet = getUserPr.getResultSet();

      if (!resultSet.next()) {
        return null;
      } else {
        return buildExerciseLog(resultSet);
      }
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public List<Workout> getWorkoutsForGroup(String muscleGroup) throws IllegalArgumentException {
    String callable = "{call get_workouts_for_group(?)}";
    List<Workout> workouts;

    try {
      CallableStatement getWorkoutsForGroup = con.prepareCall(callable);
      getWorkoutsForGroup.setString(1, muscleGroup);
      getWorkoutsForGroup.execute();

      workouts = getWorkoutResultList(getWorkoutsForGroup.getResultSet());
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return workouts;
  }

  @Override
  public List<Routine> getRoutinesWithExercise(String exerciseName)
      throws IllegalArgumentException {
    String callable = "{call get_routines_with_exercise(?)}";
    List<Routine> routines;

    try {
      CallableStatement getRoutinesWithExercise = con.prepareCall(callable);
      getRoutinesWithExercise.setString(1, exerciseName);
      getRoutinesWithExercise.execute();

      routines = getRoutineResultList(getRoutinesWithExercise.getResultSet());
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return routines;
  }

  @Override
  public List<String> getWorkoutMuscles(String workoutName)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call get_workout_muscles(?, ?)}";

    return getWorkoutRoutineMuscleResultList(callable, workoutName);
  }

  @Override
  public List<String> getRoutineMuscles(String routineName)
      throws IllegalArgumentException, IllegalStateException {
    checkLoggedIn();

    String callable = "{call get_routine_muscles(?, ?)}";

    return getWorkoutRoutineMuscleResultList(callable, routineName);
  }

  @Override
  public List<String> getMuscleAliases(String muscleName, String muscleGroup)
      throws IllegalArgumentException {
    String callable = "{call get_muscle_aliases(?, ?)}";
    List<String> muscleAliases = new ArrayList<>();

    try {
      CallableStatement getMuscleAliases = con.prepareCall(callable);
      getMuscleAliases.setString(1, muscleName);
      getMuscleAliases.setString(2, muscleGroup);
      getMuscleAliases.execute();
      ResultSet resultSet = getMuscleAliases.getResultSet();

      while (resultSet.next()) {
        muscleAliases.add(resultSet.getString(1));
      }
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return muscleAliases;
  }

  @Override
  public User getUserDetails() throws IllegalStateException {
    checkLoggedIn();

    String callable = "{call get_user_details(?)}";

    try {
      CallableStatement getUserDetails = con.prepareCall(callable);
      getUserDetails.setInt(1, getUserId());
      getUserDetails.execute();
      ResultSet resultSet = getUserDetails.getResultSet();

      resultSet.next();
      User.UserBuilder builder = User.getBuilder()
          .firstName(resultSet.getString(1))
          .lastName(resultSet.getString(2))
          .username(resultSet.getString(3));

      if (resultSet.getDouble(4) == 0.0) {
        builder.bodyWeight(null);
      } else {
        builder.bodyWeight(resultSet.getDouble(4));
      }

      if (resultSet.getInt(5) == 0) {
        builder.age(null);
      } else {
        builder.age(resultSet.getInt(5));
      }

      if (resultSet.getString(6) == null) {
        builder.sex(null);
      } else {
        builder.sex(BiologicalSex.valueOf(resultSet.getString(6).toUpperCase()));
      }

      return builder.build();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public Instructor getInstructorDetails(String socialMediaName) throws IllegalArgumentException {
    String callable = "{call get_instructor_details(?)}";

    try {
      CallableStatement getInstructorDetails = con.prepareCall(callable);
      getInstructorDetails.setInt(1, getInstructorId(socialMediaName));
      getInstructorDetails.execute();
      ResultSet resultSet = getInstructorDetails.getResultSet();

      resultSet.next();
      return Instructor.getBuilder()
          .firstName(resultSet.getString(1))
          .lastName(resultSet.getString(2))
          .socialMediaName(resultSet.getString(3))
          .youtubeUrl(resultSet.getString(4))
          .bio(resultSet.getString(5))
          .build();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  @Override
  public List<Instructor> getAllInstructors() {
    String callable = "{call get_all_instructors()}";
    List<Instructor> instructors = new ArrayList<>();

    try {
      CallableStatement getAllInstructors = con.prepareCall(callable);
      getAllInstructors.execute();
      ResultSet resultSet = getAllInstructors.getResultSet();

      while (resultSet.next()) {
        instructors.add(
            Instructor.getBuilder()
                .firstName(resultSet.getString(1))
                .lastName(resultSet.getString(2))
                .socialMediaName(resultSet.getString(3))
                .youtubeUrl(resultSet.getString(4))
                .bio(resultSet.getString(5))
                .build()
        );
      }
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return instructors;
  }

  private void checkLoggedIn() throws IllegalStateException {
    if (!loggedIn) {
      throw new IllegalStateException("Log in to your account to use this feature!");
    }
  }

  private void modifyTargetMuscles(String callable, String exerciseName,
                                   String muscleName, String muscleGroup)
      throws IllegalArgumentException {
    try {
      CallableStatement modifyTargetMuscles = con.prepareCall(callable);
      modifyTargetMuscles.setString(1, exerciseName);
      modifyTargetMuscles.setString(2, muscleName);
      modifyTargetMuscles.setString(3, muscleGroup);
      modifyTargetMuscles.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  private void addUpdateExercise(String callable, String exerciseName,
                                 String workoutName, int numSets)
      throws IllegalArgumentException {
    try {
      CallableStatement modifyExercises = con.prepareCall(callable);
      modifyExercises.setString(1, exerciseName);
      modifyExercises.setString(2, workoutName);
      modifyExercises.setInt(3, getUserId());
      modifyExercises.setInt(4, numSets);
      modifyExercises.execute();
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  private int getIntResult(String callable, String parameter)
      throws IllegalArgumentException {
    try {
      CallableStatement statement = con.prepareCall(callable);
      statement.registerOutParameter(1, Types.INTEGER);
      statement.setString(2, parameter);
      statement.execute();
      return statement.getInt(1);
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }
  }

  private List<String> getStringListFirstResultColumn(String callable)
      throws IllegalArgumentException {
    List<String> result = new ArrayList<>();

    try {
      CallableStatement statement = con.prepareCall(callable);
      statement.execute();
      ResultSet resultSet = statement.getResultSet();

      while (resultSet.next()) {
        result.add(resultSet.getString(1));
      }
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return result;
  }

  private List<Exercise> getExerciseResultList(ResultSet resultSet) throws SQLException {
    List<Exercise> exercises = new ArrayList<>();

    while (resultSet.next()) {
      Exercise exercise = Exercise.getBuilder()
          .name(resultSet.getString(1))
          .difficulty(ExerciseDifficulty.valueOf(resultSet.getString(2).toUpperCase()))
          .description(resultSet.getString(3))
          .equipmentName(resultSet.getString(4))
          .build();
      exercises.add(exercise);
    }

    return exercises;
  }

  private List<Workout> getWorkoutResultList(ResultSet resultSet) throws SQLException {
    List<Workout> workouts = new ArrayList<>();

    while (resultSet.next()) {
      Workout workout = Workout.getBuilder()
          .name(resultSet.getString(1))
          .creatorId(resultSet.getInt(2))
          .workoutType(WorkoutType.valueOf(resultSet.getString(3).toUpperCase()))
          .duration(resultSet.getDouble(4))
          .description(resultSet.getString(5))
          .build();
      workouts.add(workout);
    }

    return workouts;
  }

  private List<Routine> getRoutineResultList(ResultSet resultSet) throws SQLException {
    List<Routine> routines = new ArrayList<>();

    while (resultSet.next()) {
      Routine routine = Routine.getBuilder()
          .name(resultSet.getString(1))
          .creatorId(resultSet.getInt(2))
          .involvementLevel(InvolvementLevel.valueOf(resultSet.getString(3).toUpperCase()))
          .description(resultSet.getString(4))
          .build();
      routines.add(routine);
    }

    return routines;
  }

  private ExerciseLog buildExerciseLog(ResultSet resultSet) throws SQLException {
    ExerciseLog.ExerciseLogBuilder builder = ExerciseLog.getBuilder()
        .name(resultSet.getString(1))
        .date(resultSet.getDate(2).toLocalDate());

    if (resultSet.getString(3) != null) {
      builder = builder.weight(resultSet.getDouble(3));
    } else {
      builder = builder.weight(null);
    }

    if (resultSet.getString(4) != null) {
      builder = builder.reps(resultSet.getInt(4));
    } else {
      builder = builder.reps(null);
    }

    return builder.build();
  }

  private List<String> getWorkoutRoutineMuscleResultList(String callable,
                                                         String workoutRoutineName) {
    List<String> muscles = new ArrayList<>();

    try {
      CallableStatement getRoutineMuscles = con.prepareCall(callable);
      getRoutineMuscles.setString(1, workoutRoutineName);
      getRoutineMuscles.setInt(2, getUserId());
      getRoutineMuscles.execute();
      ResultSet resultSet = getRoutineMuscles.getResultSet();

      while (resultSet.next()) {
        muscles.add(resultSet.getString(1));
      }
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return muscles;
  }

  private List<Workout> getCreatorWorkouts(String callable, String creator)
      throws IllegalArgumentException {
    List<Workout> workouts;

    try {
      CallableStatement getUserWorkouts = con.prepareCall(callable);
      getUserWorkouts.setString(1, creator);
      getUserWorkouts.execute();
      ResultSet resultSet = getUserWorkouts.getResultSet();

      workouts = getWorkoutResultList(resultSet);
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return workouts;
  }

  private List<Routine> getCreatorRoutines(String callable, String creator)
      throws IllegalArgumentException {
    List<Routine> routines;

    try {
      CallableStatement getCreatorRoutines = con.prepareCall(callable);
      getCreatorRoutines.setString(1, creator);
      getCreatorRoutines.execute();
      ResultSet resultSet = getCreatorRoutines.getResultSet();

      routines = getRoutineResultList(resultSet);
    } catch (SQLException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return routines;
  }

  private int getInstructorId(String socialMediaName) throws IllegalArgumentException {
    String callable = "{? = call get_instructor_id(?)}";

    return getIntResult(callable, socialMediaName);
  }
}
