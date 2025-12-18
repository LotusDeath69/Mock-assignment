package Interactions;

import Command.Controller;
import Command.TurnOnCommand;
import Devices.AbstractSmartComponent;
import Devices.Dashboard;
import Devices.DeviceGroup;
import Devices.SmartComponent;

import java.util.Objects;

public class TouchScreenStrategy extends AbstractInteractionStrategy {
    private Controller controller = new Controller();
    public TouchScreenStrategy(DeviceGroup root, Dashboard dashboard) {
        super(root, dashboard);
    }

    @Override
    public boolean handleInput(String input) {
        if (Objects.equals(input, "Touched living room TV on button")) {
            String targetName = "living room";
            SmartComponent TV = findDevice(targetName);

            if (TV != null) {
                TurnOnCommand cmd = new TurnOnCommand(TV);
                controller.addCommand(cmd);
                controller.execute();

                dashboard.notify("Success");
                return true;
            }
            dashboard.notify("Device not found");
        }
        return false;
    }
}
