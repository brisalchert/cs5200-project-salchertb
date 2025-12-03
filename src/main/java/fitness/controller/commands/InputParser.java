package fitness.controller.commands;

/**
 * This interface represents the behaviors offered by a parser for user input for the Fitness
 * Application. The parser is capable of parsing an input string and returning a relevant command.
 */
public interface InputParser {
  /**
   * Parses the given input string and returns a command to be executed by the controller. Throws
   * an {@link IllegalArgumentException} if the provided input does not map to a command.
   *
   * @param input the string of user input
   * @return the Command created from the parsed input
   * @throws IllegalArgumentException if the input is invalid
   */
  Command parseInput(String input) throws IllegalArgumentException;
}
