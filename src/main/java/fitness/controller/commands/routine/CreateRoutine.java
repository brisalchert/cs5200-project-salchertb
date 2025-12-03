package fitness.controller.commands.routine;

import fitness.controller.commands.Command;
import fitness.model.FitnessModel;
import fitness.model.Routine;
import fitness.view.FitnessView;

/**
 * This class represents a command for creating a new workout routine in the Fitness Application.
 */
public class CreateRoutine implements Command {
  private final Routine.RoutineBuilder routineBuilder;

  /**
   * Constructs a new CreateRoutine command with the given routine builder.
   *
   * @param routineBuilder the routine builder
   */
  public CreateRoutine(Routine.RoutineBuilder routineBuilder) {
    this.routineBuilder = routineBuilder;
  }

  @Override
  public void execute(FitnessModel model, FitnessView view) {
    routineBuilder.creatorId(model.getUserId());
    Routine routine = routineBuilder.build();
    model.createRoutine(routine);
    view.displayResultMessage("Successfully created routine '" + routine.name + "'");
  }
}
