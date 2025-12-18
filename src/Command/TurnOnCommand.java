package Command;

import Devices.SmartComponent;

public class TurnOnCommand implements Command{
    private SmartComponent device;

    public TurnOnCommand(SmartComponent device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.turnOn();
    }

}
