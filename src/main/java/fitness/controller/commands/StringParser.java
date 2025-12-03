package fitness.controller.commands;

import fitness.controller.commands.equipment.GetAllEquipment;
import fitness.controller.commands.exercise.CreateExercise;
import fitness.controller.commands.muscle.GetAllMuscleGroups;
import fitness.controller.commands.muscle.GetAllMuscles;
import fitness.controller.commands.muscle.GetMuscleAliases;
import fitness.controller.commands.muscle.GetNumMuscles;
import fitness.controller.commands.muscle.GetWorkoutsForGroup;
import fitness.model.Exercise;
import fitness.model.ExerciseDifficulty;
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
    String[] parts;
    String command;
    String arguments;

    try {
      parts = input.split(":");
      command = parts[0].trim();
      arguments = parts[1].trim();
    } catch (ArrayIndexOutOfBoundsException e) {
      throw new IllegalArgumentException(
          "Invalid input -- expected <command> : <arguments>"
      );
    }

    Function<String, Command> init = commandMap.getOrDefault(command, null);

    if (init == null) {
      throw new IllegalArgumentException("No such command: " + command);
    }

    return init.apply(arguments);
  }

  private void initCommands() {
    commandMap.put("get all equipment", input -> new GetAllEquipment());
    commandMap.put("get num muscles", this::parseGetNumMuscles);
    commandMap.put("get workouts for group", this::parseGetWorkoutsForGroup);
    commandMap.put("get muscle alias", this::parseGetMuscleAliases);
    commandMap.put("get all muscles", input -> new GetAllMuscles());
    commandMap.put("get all muscle groups", input -> new GetAllMuscleGroups());
    commandMap.put("create exercise", this::parseCreateExercise);
  }

  private Command parseGetNumMuscles(String input) {
    return new GetNumMuscles(input);
  }

  private Command parseGetWorkoutsForGroup(String input) {
    return new GetWorkoutsForGroup(input);
  }

  private Command parseGetMuscleAliases(String input) {
    String[] parts = input.split(" ");

    if (parts.length != 2) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <muscle name> <muscle group name>"
      );
    }

    return new GetMuscleAliases(parts[0], parts[1]);
  }

  private Command parseCreateExercise(String input) {
    String description;

    try {
      description = input.substring(input.indexOf("\"") + 1, input.lastIndexOf("\""));
    } catch (IndexOutOfBoundsException e) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <exercise name> <difficulty> \"<description>\""
              + "<equipment name>"
      );
    }

    String[] before = input.substring(0, input.indexOf("\"")).trim().split(" ");

    if (before.length != 2) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <exercise name> <difficulty> \"<description>\""
              + "<equipment name>"
      );
    }

    String[] after = input.substring(input.lastIndexOf("\"") + 1).trim().split(" ");

    if (after.length != 1) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <exercise name> <difficulty> \"<description>\""
              + "<equipment name>"
      );
    }

    ExerciseDifficulty difficulty;

    try {
      difficulty = parseDifficulty(before[1]);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(
          "Incorrect command parameters -- expected <exercise name> <difficulty> \"<description>\""
              + "<equipment name>"
      );
    }

    Exercise exercise = Exercise.getBuilder()
        .name(before[0])
        .difficulty(difficulty)
        .description(description)
        .equipmentName(after[0])
        .build();

    return new CreateExercise(exercise);
  }

  private ExerciseDifficulty parseDifficulty(String input) {
    try {
      return ExerciseDifficulty.valueOf(input);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid exercise difficulty: " + input);
    }
  }
}
