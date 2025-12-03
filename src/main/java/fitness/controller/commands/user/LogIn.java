package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for logging in to the Fitness Application.
 */
public class LogIn implements Command {
  private final String username;
  private final String password;

  /**
   * Constructs a new LogIn command with the given username and password.
   *
   * @param username the username of the user
   * @param password the password of the user
   */
  public LogIn(String username, String password) {
    this.username = username;
    this.password = password;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    boolean success = model.logIn(username, password);

    if (success) {
      view.displayResultMessage("Successfully logged in as user '" + username + "'");
    } else {
      view.displayErrorMessage("Incorrect username or password");
    }
  }
}
