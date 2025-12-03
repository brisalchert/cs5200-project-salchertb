package fitness.controller.commands.user;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;

/**
 * This class represents a command for signing up for an account in the Fitness Application.
 */
public class SignUp implements Command {
  private final String firstName;
  private final String lastName;
  private final String username;
  private final String password;

  /**
   * Constructs a new SignUp command with the given first name, last name, username, and password.
   *
   * @param firstName the first name of the new user
   * @param lastName the last name of the new user
   * @param username the username of the new user
   * @param password the password of the new user
   */
  public SignUp(String firstName, String lastName, String username, String password) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.password = password;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    model.signUp(username, password, firstName, lastName);
    view.displayResultMessage("Successfully signed up as user '" + username + "'");
  }
}
