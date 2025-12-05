package fitness.controller.commands.help;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for showing a list of all commands related to users.
 */
public class ShowUserCommands implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    view.displayResultMessage(
        "Showing all user-related commands:\n"
            + "- [get user details]\n\t(returns the details for the current user)\n\n"
            + "- [get user id]\n\t(returns the ID of the current user)\n\n"
            + "- [get user logs]\n\t(returns all exercise logs for the current user)\n\n"
            + "- [get user pr: \"<exercise name>\"]\n\t"
            + "(returns the exercise log for the current user with the "
            + "highest weight lifted for the given exercise)\n\n"
            + "- [get user routines]\n\t(returns all routines created by the current user)\n\n"
            + "- [get user workouts]\n\t(returns all workouts created by the current user)\n\n"
            + "- [log exercise: \"<exercise name>\" <date performed> <weight> <reps>]\n\t"
            + "(records the performance of this exercise with the given information)\n\n"
            + "- [log in: <username> <password>]\n\t"
            + "(logs in to the account with the given credentials)\n\n"
            + "- [sign up: <first name> <last name> <username> <password>]\n\t"
            + "(creates a new account using the given user information and credentials)\n\n"
            + "- [update body weight: <body weight>]\n\t"
            + "(updates the body weight (in pounds) for the current user; can be NULL)\n\n"
            + "- [update age: <age>]\n\t"
            + "(updates the age for the current user; can be NULL)\n\n"
            + "- [update sex: <biological sex>]\n\t"
            + "(updates the biological sex for the current user; can be NULL)"
    );
  }
}
