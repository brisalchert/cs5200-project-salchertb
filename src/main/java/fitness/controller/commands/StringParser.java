package fitness.controller.commands;

import fitness.controller.commands.equipment.GetAllEquipment;
import fitness.controller.commands.exercise.AddTargetMuscle;
import fitness.controller.commands.exercise.CreateExercise;
import fitness.controller.commands.exercise.GetAllExercises;
import fitness.controller.commands.exercise.GetRoutinesWithExercise;
import fitness.controller.commands.exercise.RemoveTargetMuscle;
import fitness.controller.commands.help.ShowEquipmentCommands;
import fitness.controller.commands.help.ShowExerciseCommands;
import fitness.controller.commands.help.ShowInstructorCommands;
import fitness.controller.commands.help.ShowMuscleCommands;
import fitness.controller.commands.help.ShowRoutineCommands;
import fitness.controller.commands.help.ShowUserCommands;
import fitness.controller.commands.help.ShowWorkoutCommands;
import fitness.controller.commands.instructor.GetAllInstructors;
import fitness.controller.commands.instructor.GetInstructorDetails;
import fitness.controller.commands.instructor.GetInstructorRoutines;
import fitness.controller.commands.instructor.GetInstructorWorkouts;
import fitness.controller.commands.instructor.GetNumInstructorWorkouts;
import fitness.controller.commands.muscle.GetAllMuscleGroups;
import fitness.controller.commands.muscle.GetAllMuscles;
import fitness.controller.commands.muscle.GetMuscleAliases;
import fitness.controller.commands.muscle.GetNumMuscles;
import fitness.controller.commands.muscle.GetWorkoutsForGroup;
import fitness.controller.commands.routine.AddWorkout;
import fitness.controller.commands.routine.CreateRoutine;
import fitness.controller.commands.routine.DeleteRoutine;
import fitness.controller.commands.routine.GetRoutineMuscles;
import fitness.controller.commands.routine.GetRoutineWorkouts;
import fitness.controller.commands.routine.RemoveWorkout;
import fitness.controller.commands.routine.UpdateWorkout;
import fitness.controller.commands.user.GetUserDetails;
import fitness.controller.commands.user.GetUserId;
import fitness.controller.commands.user.GetUserLogs;
import fitness.controller.commands.user.GetUserPr;
import fitness.controller.commands.user.GetUserRoutines;
import fitness.controller.commands.user.GetUserWorkouts;
import fitness.controller.commands.user.LogExercise;
import fitness.controller.commands.user.LogIn;
import fitness.controller.commands.user.SignUp;
import fitness.controller.commands.user.UpdateAge;
import fitness.controller.commands.user.UpdateBodyWeight;
import fitness.controller.commands.user.UpdateSex;
import fitness.controller.commands.workout.AddExercise;
import fitness.controller.commands.workout.CreateWorkout;
import fitness.controller.commands.workout.DeleteWorkout;
import fitness.controller.commands.workout.GetNumExercises;
import fitness.controller.commands.workout.GetWorkoutExercises;
import fitness.controller.commands.workout.GetWorkoutMuscles;
import fitness.controller.commands.workout.RemoveExercise;
import fitness.controller.commands.workout.UpdateExercise;
import fitness.model.BiologicalSex;
import fitness.model.Exercise;
import fitness.model.ExerciseDifficulty;
import fitness.model.ExerciseLog;
import fitness.model.InvolvementLevel;
import fitness.model.Routine;
import fitness.model.Workout;
import fitness.model.WorkoutType;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * This class implements {@link InputParser} and represents a parser for string inputs from the
 * console typed by the user. The parser retrieves commands for the controller to execute based
 * on the parsed input.
 */
public class StringParser implements InputParser {
  private final Map<String, Function<String, Command>> commandMap;

  /**
   * Constructs a new StringParser and initializes its command map.
   */
  public StringParser() {
    commandMap = new HashMap<>();
    initCommands();
  }

  @Override
  public Command parseInput(String input) throws IllegalArgumentException {
    String[] parts = getCommandAndArguments(input);
    String command = parts[0];
    String arguments = parts[1];

    Function<String, Command> init = commandMap.getOrDefault(command, null);

    if (init == null) {
      throw new IllegalArgumentException("No such command: " + command);
    }

    return init.apply(arguments);
  }

  private void initCommands() {
    commandMap.put("menu", this::parseShowMenu);
    commandMap.put("help equipment", this::parseShowEquipmentCommands);
    commandMap.put("help exercise", this::parseShowExerciseCommands);
    commandMap.put("help instructor", this::parseShowInstructorCommands);
    commandMap.put("help muscle", this::parseShowMuscleCommands);
    commandMap.put("help routine", this::parseShowRoutineCommands);
    commandMap.put("help user", this::parseShowUserCommands);
    commandMap.put("help workout", this::parseShowWorkoutCommands);
    commandMap.put("get all equipment", this::parseGetAllEquipment);
    commandMap.put("get num muscles", this::parseGetNumMuscles);
    commandMap.put("get workouts for group", this::parseGetWorkoutsForGroup);
    commandMap.put("get muscle aliases", this::parseGetMuscleAliases);
    commandMap.put("get all muscles", this::parseGetAllMuscles);
    commandMap.put("get all muscle groups", this::parseGetAllMuscleGroups);
    commandMap.put("create exercise", this::parseCreateExercise);
    commandMap.put("add target muscle", this::parseAddTargetMuscle);
    commandMap.put("remove target muscle", this::parseRemoveTargetMuscle);
    commandMap.put("get all exercises", this::parseGetAllExercises);
    commandMap.put("get routines with exercise", this::parseGetRoutinesWithExercise);
    commandMap.put("create workout", this::parseCreateWorkout);
    commandMap.put("delete workout", this::parseDeleteWorkout);
    commandMap.put("add exercise", this::parseAddExercise);
    commandMap.put("remove exercise", this::parseRemoveExercise);
    commandMap.put("update exercise", this::parseUpdateExercise);
    commandMap.put("get num exercises", this::parseGetNumExercises);
    commandMap.put("get workout exercises", this::parseGetWorkoutExercises);
    commandMap.put("get workout muscles", this::parseGetWorkoutMuscles);
    commandMap.put("create routine", this::parseCreateRoutine);
    commandMap.put("delete routine", this::parseDeleteRoutine);
    commandMap.put("add workout", this::parseAddWorkout);
    commandMap.put("remove workout", this::parseRemoveWorkout);
    commandMap.put("update workout", this::parseUpdateWorkout);
    commandMap.put("get routine muscles", this::parseGetRoutineMuscles);
    commandMap.put("get routine workouts", this::parseGetRoutineWorkouts);
    commandMap.put("log in", this::parseLogIn);
    commandMap.put("sign up", this::parseSignUp);
    commandMap.put("get user id", this::parseGetUserId);
    commandMap.put("update body weight", this::parseUpdateBodyWeight);
    commandMap.put("update age", this::parseUpdateAge);
    commandMap.put("update sex", this::parseUpdateSex);
    commandMap.put("log exercise", this::parseLogExercise);
    commandMap.put("get user details", this::parseGetUserDetails);
    commandMap.put("get user logs", this::parseGetUserLogs);
    commandMap.put("get user pr", this::parseGetUserPr);
    commandMap.put("get user workouts", this::parseGetUserWorkouts);
    commandMap.put("get user routines", this::parseGetUserRoutines);
    commandMap.put("get instructor details", this::parseGetInstructorDetails);
    commandMap.put("get num instructor workouts", this::parseGetNumInstructorWorkouts);
    commandMap.put("get instructor workouts", this::parseGetInstructorWorkouts);
    commandMap.put("get instructor routines", this::parseGetInstructorRoutines);
    commandMap.put("get all instructors", this::parseGetAllInstructors);
  }

  private Command parseShowMenu(String input) {
    validateNoArguments(input);

    return new ShowMenu();
  }

  private Command parseShowEquipmentCommands(String input) {
    validateNoArguments(input);

    return new ShowEquipmentCommands();
  }

  private Command parseShowExerciseCommands(String input) {
    validateNoArguments(input);

    return new ShowExerciseCommands();
  }

  private Command parseShowInstructorCommands(String input) {
    validateNoArguments(input);

    return new ShowInstructorCommands();
  }

  private Command parseShowMuscleCommands(String input) {
    validateNoArguments(input);

    return new ShowMuscleCommands();
  }

  private Command parseShowRoutineCommands(String input) {
    validateNoArguments(input);

    return new ShowRoutineCommands();
  }

  private Command parseShowUserCommands(String input) {
    validateNoArguments(input);

    return new ShowUserCommands();
  }

  private Command parseShowWorkoutCommands(String input) {
    validateNoArguments(input);

    return new ShowWorkoutCommands();
  }

  private Command parseGetAllEquipment(String input) {
    validateNoArguments(input);

    return new GetAllEquipment();
  }

  private Command parseGetNumMuscles(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <muscle group>"
      );
    }

    return new GetNumMuscles(input);
  }

  private Command parseGetWorkoutsForGroup(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <muscle group>"
      );
    }

    return new GetWorkoutsForGroup(input);
  }

  private Command parseGetMuscleAliases(String input) {
    String[] parts = parseQuoteString(input);

    if (parts.length != 2) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<muscle name>\" <muscle group name>"
      );
    }

    return new GetMuscleAliases(parts[0], parts[1]);
  }

  private Command parseGetAllMuscles(String input) {
    validateNoArguments(input);

    return new GetAllMuscles();
  }

  private Command parseGetAllMuscleGroups(String input) {
    validateNoArguments(input);

    return new GetAllMuscleGroups();
  }

  private Command parseCreateExercise(String input) {
    String errorMessage = "Incorrect command parameters -- expected \"<exercise name>\" "
        + "<difficulty> \"<description>\" \"<equipment name>\"";
    String[] parts = parseQuoteString(input);

    if (parts.length != 4) {
      throw new IllegalArgumentException(errorMessage);
    }

    parts[3] = parseEquipmentName(parts[3]);

    ExerciseDifficulty difficulty;

    try {
      difficulty = parseDifficulty(parts[1]);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    Exercise exercise = Exercise.getBuilder()
        .name(parts[0])
        .difficulty(difficulty)
        .description(parts[2])
        .equipmentName(parts[3])
        .build();

    return new CreateExercise(exercise);
  }

  private Command parseAddTargetMuscle(String input) {
    String[] parts = parseQuoteString(input);

    if (parts.length != 3) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<exercise name>\" \"<muscle name>\""
              + " <muscle group name>"
      );
    }

    return new AddTargetMuscle(parts[0], parts[1], parts[2]);
  }

  private Command parseRemoveTargetMuscle(String input) {
    String[] parts = parseQuoteString(input);

    if (parts.length != 3) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<exercise name>\" \"<muscle name>\""
              + " <muscle group name>"
      );
    }

    return new RemoveTargetMuscle(parts[0], parts[1], parts[2]);
  }

  private Command parseGetAllExercises(String input) {
    validateNoArguments(input);

    return new GetAllExercises();
  }

  private Command parseGetRoutinesWithExercise(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<exercise name>\""
      );
    }

    input = input.replace("\"", "");

    return new GetRoutinesWithExercise(input);
  }

  private Command parseCreateWorkout(String input) {
    String errorMessage = "Incorrect command parameters -- expected \"<workout name>\" "
        + "<workout type> <duration> \"<description>\"";
    String[] parts = parseQuoteString(input);

    if (parts.length != 4) {
      throw new IllegalArgumentException(errorMessage);
    }

    WorkoutType workoutType;

    try {
      workoutType = parseWorkoutType(parts[1]);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    double duration;

    try {
      duration = parseDuration(parts[2]);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    Workout.WorkoutBuilder builder = Workout.getBuilder()
        .name(parts[0])
        .workoutType(workoutType)
        .duration(duration)
        .description(parts[3]);

    return new CreateWorkout(builder);
  }

  private Command parseDeleteWorkout(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<workout name>\""
      );
    }

    input = input.replace("\"", "");

    return new DeleteWorkout(input);
  }

  private Command parseGetNumExercises(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<workout name>\""
      );
    }

    input = input.replace("\"", "");

    return new GetNumExercises(input);
  }

  private Command parseGetWorkoutExercises(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<workout name>\""
      );
    }

    input = input.replace("\"", "");

    return new GetWorkoutExercises(input);
  }

  private Command parseGetWorkoutMuscles(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<workout name>\""
      );
    }

    input = input.replace("\"", "");

    return new GetWorkoutMuscles(input);
  }

  private Command parseAddExercise(String input) {
    String errorMessage = "Incorrect command parameters -- expected \"<exercise name>\" "
        + "\"<workout name>\" <number of sets>";
    String[] parts = getParamsAddUpdateExercise(input, errorMessage);

    Integer numberOfSets;

    try {
      numberOfSets = parseNumberOfSets(parts[2]);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    return new AddExercise(parts[0], parts[1], numberOfSets);
  }

  private Command parseRemoveExercise(String input) {
    String[] parts = parseQuoteString(input);

    if (parts.length != 2) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<exercise name>\" \"<workout name>\""
      );
    }

    return new RemoveExercise(parts[0], parts[1]);
  }

  private Command parseUpdateExercise(String input) {
    String errorMessage = "Incorrect command parameters -- expected \"<exercise name>\" "
        + "\"<workout name>\" <number of sets>";
    String[] parts = getParamsAddUpdateExercise(input, errorMessage);

    Integer numberOfSets;

    try {
      numberOfSets = parseNumberOfSets(parts[2]);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    return new UpdateExercise(parts[0], parts[1], numberOfSets);
  }

  private Command parseCreateRoutine(String input) {
    String errorMessage = "Incorrect command parameters -- expected \"<routine name>\" "
        + "<involvement level> \"<description>\"";
    String[] parts = parseQuoteString(input);

    if (parts.length != 3) {
      throw new IllegalArgumentException(errorMessage);
    }

    InvolvementLevel involvementLevel;

    try {
      involvementLevel = parseInvolvementLevel(parts[1]);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    Routine.RoutineBuilder builder = Routine.getBuilder()
        .name(parts[0])
        .involvementLevel(involvementLevel)
        .description(parts[2]);

    return new CreateRoutine(builder);
  }

  private Command parseDeleteRoutine(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<routine name>\""
      );
    }

    input = input.replace("\"", "");

    return new DeleteRoutine(input);
  }

  private Command parseAddWorkout(String input) {
    String errorMessage = "Incorrect command parameters -- expected \"<routine name>\" <position> "
        + "\"<workout name>\" <rest days>";
    String[] parts = parseQuoteString(input);

    if (parts.length != 4) {
      throw new IllegalArgumentException(errorMessage);
    }

    int position;

    try {
      position = Integer.parseInt(parts[1]);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    int restDays;

    try {
      restDays = Integer.parseInt(parts[3]);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    return new AddWorkout(parts[0], position, parts[2], restDays);
  }

  private Command parseRemoveWorkout(String input) {
    String errorMessage = "Incorrect command parameters -- expected \"<routine name>\" <position>";
    String[] parts = parseQuoteString(input);

    if (parts.length != 2) {
      throw new IllegalArgumentException(errorMessage);
    }

    int position;

    try {
      position = Integer.parseInt(parts[1]);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    return new RemoveWorkout(parts[0], position);
  }

  private Command parseUpdateWorkout(String input) {
    String errorMessage = "Incorrect command parameters -- expected \"<routine name>\" <position> "
        + "<rest days>";
    String[] parts = parseQuoteString(input);

    if (parts.length != 3) {
      throw new IllegalArgumentException(errorMessage);
    }

    int position;

    try {
      position = Integer.parseInt(parts[1]);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    int restDays;

    try {
      restDays = Integer.parseInt(parts[2]);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    return new UpdateWorkout(parts[0], position, restDays);
  }

  private Command parseGetRoutineMuscles(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<routine name>\""
      );
    }

    input = input.replace("\"", "");

    return new GetRoutineMuscles(input);
  }

  private Command parseGetRoutineWorkouts(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<routine name>\""
      );
    }

    input = input.replace("\"", "");

    return new GetRoutineWorkouts(input);
  }

  private Command parseLogIn(String input) {
    String[] parts = input.split(" ");

    if (parts.length != 2) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <username> <password>"
      );
    }

    return new LogIn(parts[0], parts[1]);
  }

  private Command parseSignUp(String input) {
    String[] parts = input.split(" ");

    if (parts.length != 4) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <first name> <last name> <username> <password>"
      );
    }

    return new SignUp(parts[0], parts[1], parts[2], parts[3]);
  }

  private Command parseGetUserId(String input) {
    validateNoArguments(input);

    return new GetUserId();
  }

  private Command parseUpdateBodyWeight(String input) {
    String errorMessage = "Incorrect command parameters -- expected <body weight>";

    if (input.isEmpty()) {
      throw new IllegalArgumentException(errorMessage);
    }

    Double bodyWeight;

    try {
      bodyWeight = parseWeight(input);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    return new UpdateBodyWeight(bodyWeight);
  }

  private Command parseUpdateAge(String input) {
    String errorMessage = "Incorrect command parameters -- expected <age>";

    if (input.isEmpty()) {
      throw new IllegalArgumentException(errorMessage);
    }

    Integer age;

    try {
      age = parseAge(input);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    return new UpdateAge(age);
  }

  private Command parseUpdateSex(String input) {
    String errorMessage = "Incorrect command parameters -- expected <biological sex>";

    if (input.isEmpty()) {
      throw new IllegalArgumentException(errorMessage);
    }

    BiologicalSex sex;

    try {
      sex = parseBiologicalSex(input);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(e.getMessage());
    }

    return new UpdateSex(sex);
  }

  private Command parseLogExercise(String input) {
    String errorMessage = "Incorrect command parameters -- expected \"<exercise name>\" "
        + "<date performed> <weight> <reps>";
    String[] parts = parseQuoteString(input);

    if (parts.length != 4) {
      throw new IllegalArgumentException(errorMessage);
    }

    LocalDate date;

    try {
      date = parseDate(parts[1]);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    Double weight;

    try {
      weight = parseWeight(parts[2]);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    Integer reps;

    try {
      reps = parseReps(parts[3]);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(errorMessage);
    }

    ExerciseLog log = ExerciseLog.getBuilder()
        .name(parts[0])
        .date(date)
        .weight(weight)
        .reps(reps)
        .build();

    return new LogExercise(log);
  }

  private Command parseGetUserDetails(String input) {
    validateNoArguments(input);

    return new GetUserDetails();
  }

  private Command parseGetUserLogs(String input) {
    validateNoArguments(input);

    return new GetUserLogs();
  }

  private Command parseGetUserPr(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected \"<exercise name>\""
      );
    }

    input = input.replace("\"", "");

    return new GetUserPr(input);
  }

  private Command parseGetUserWorkouts(String input) {
    validateNoArguments(input);

    return new GetUserWorkouts();
  }

  private Command parseGetUserRoutines(String input) {
    validateNoArguments(input);

    return new GetUserRoutines();
  }

  private Command parseGetInstructorDetails(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <social media name>"
      );
    }

    return new GetInstructorDetails(input);
  }

  private Command parseGetNumInstructorWorkouts(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <social media name>"
      );
    }

    return new GetNumInstructorWorkouts(input);
  }

  private Command parseGetInstructorWorkouts(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <social media name>"
      );
    }

    return new GetInstructorWorkouts(input);
  }

  private Command parseGetInstructorRoutines(String input) {
    if (input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <social media name>"
      );
    }

    return new GetInstructorRoutines(input);
  }

  private Command parseGetAllInstructors(String input) {
    validateNoArguments(input);

    return new GetAllInstructors();
  }

  private ExerciseDifficulty parseDifficulty(String input) {
    try {
      return ExerciseDifficulty.valueOf(input.toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid exercise difficulty: " + input);
    }
  }

  private WorkoutType parseWorkoutType(String input) {
    try {
      return WorkoutType.valueOf(input.toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid workout type: " + input);
    }
  }

  private InvolvementLevel parseInvolvementLevel(String input) {
    try {
      return InvolvementLevel.valueOf(input.toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid involvement level: " + input);
    }
  }

  private String[] parseQuoteString(String input) {
    String[] parts = input.split(" (?=(([^\"]*\"){2})*[^\"]*$)");

    for (int i = 0; i < parts.length; i++) {
      parts[i] = parts[i].replace("\"", "").trim();
    }

    return parts;
  }

  private double parseDuration(String input) {
    try {
      return Double.parseDouble(input);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Invalid workout duration: " + input);
    }
  }

  private Integer parseNumberOfSets(String input) {
    if (input.equals("null")) {
      return null;
    }

    try {
      return Integer.parseInt(input);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Invalid number of sets: " + input);
    }
  }

  private Double parseWeight(String input) {
    if (input.equals("null")) {
      return null;
    }

    try {
      return Double.parseDouble(input);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Invalid weight: " + input);
    }
  }

  private Integer parseAge(String input) {
    if (input.equals("null")) {
      return null;
    }

    try {
      return Integer.parseInt(input);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Invalid age: " + input);
    }
  }

  private BiologicalSex parseBiologicalSex(String input) {
    if (input.equals("null")) {
      return null;
    }

    try {
      return BiologicalSex.valueOf(input.toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid biological sex: " + input);
    }
  }

  private LocalDate parseDate(String input) {
    try {
      return LocalDate.parse(input);
    } catch (DateTimeParseException e) {
      throw new IllegalArgumentException("Invalid date: " + input);
    }
  }

  private Integer parseReps(String input) {
    if (input.equals("null")) {
      return null;
    }

    try {
      return Integer.parseInt(input);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Invalid reps: " + input);
    }
  }

  private String parseEquipmentName(String input) {
    if (input.equals("null")) {
      return null;
    }

    return input;
  }

  private void validateNoArguments(String input) {
    if (!input.isEmpty()) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected no arguments"
      );
    }
  }

  private String[] getCommandAndArguments(String input) {
    String command;
    String arguments;

    if (!input.contains(":")) {
      command = input.trim();
      arguments = "";
    } else {
      String[] parts = input.split(":");

      if (parts.length != 2) {
        command = parts[0].trim();
        arguments = "";
      } else {
        command = parts[0].trim();
        arguments = parts[1].trim();
      }
    }

    return new String[] {command, arguments};
  }

  private String[] getParamsAddUpdateExercise(String input, String errorMessage) {
    String[] parts = parseQuoteString(input);

    if (parts.length != 3) {
      throw new IllegalArgumentException(errorMessage);
    }

    return parts;
  }
}
