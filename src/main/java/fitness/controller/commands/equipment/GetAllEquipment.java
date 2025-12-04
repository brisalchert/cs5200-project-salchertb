package fitness.controller.commands.equipment;

import fitness.controller.commands.Command;
import fitness.model.Equipment;
import fitness.model.FitnessModel;
import fitness.view.FitnessView;
import java.util.List;

/**
 * This class represents a command for getting all exercise equipment information.
 */
public class GetAllEquipment implements Command {
  @Override
  public void execute(FitnessModel model, FitnessView view) {
    List<Equipment> equipmentList = model.getAllEquipment();
    view.displayResultMessage("Showing all exercise equipment:");

    for (Equipment equipment : equipmentList) {
      view.displayEquipment(equipment);
    }
  }
}
