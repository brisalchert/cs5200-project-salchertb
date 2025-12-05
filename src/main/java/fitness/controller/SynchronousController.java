package fitness.controller;

import fitness.controller.commands.Command;
import fitness.controller.commands.InputParser;
import fitness.controller.commands.StringParser;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;

/**
 * This class implements {@link FitnessController} and represents a synchronous MVC controller for
 * the Fitness Application. The controller expects to receive valid commands one after another,
 * which it processes and uses to communicate with the model and view.
 */
public class SynchronousController implements FitnessController {
  private final FitnessModel model;
  private final FitnessView view;
  private final Readable in;
  private final InputParser parser;

  /**
   * Constructs a new SynchronousController with the given input, model, and view.
   *
   * @param in    the Readable for getting user input
   * @param model the model instance
   * @param view  the view instance
   */
  public SynchronousController(Readable in, FitnessModel model, FitnessView view) {
    this.in = in;
    this.model = model;
    this.view = view;
    parser = new StringParser();
  }

  @Override
  public void go() {
    Scanner scanner = new Scanner(in);
    getConnection(scanner);

    view.displayResultMessage("Database connection successfully established!");
    view.displayWelcomeMessage();
    view.displayMainMenu();

    while (scanner.hasNextLine()) {
      String input = scanner.nextLine().toLowerCase();

      if (input.isEmpty()) {
        continue;
      }

      if (input.equals("quit")) {
        break;
      }

      try {
        Command command = parser.parseInput(input);
        command.execute(model, view);
      } catch (IllegalArgumentException | IllegalStateException e) {
        view.displayErrorMessage(e.getMessage());
      }
    }

    try {
      model.closeConnection();
      view.displayResultMessage("Database connection successfully closed");
    } catch (SQLException e) {
      view.displayErrorMessage("Error closing database connection: " + e.getMessage());
    } finally {
      scanner.close();
    }
  }

  private void getConnection(Scanner input) {
    String url = "jdbc:mysql://localhost:3306/project_salchertb";

    while (true) {
      System.out.println("Enter your MySQL credentials:");
      System.out.print("Username: ");

      String username = input.next();
      char[] password = System.console().readPassword("Password: ");

      try {
        model.openConnection(url, username, new String(password));

        break;
      } catch (SQLException e) {
        view.displayErrorMessage("Invalid credentials for database. Please try again.");
      } catch (ClassNotFoundException e) {
        view.displayErrorMessage("Could not load JDBC driver");
        view.displayErrorMessage(e.getMessage());

        System.exit(1);
      } finally {
        if (password != null) {
          Arrays.fill(password, ' ');
        }
      }
    }
  }
}
