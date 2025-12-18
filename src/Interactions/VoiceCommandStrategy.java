package Interactions;

import Devices.Dashboard;
import Devices.DeviceGroup;
import Devices.SmartComponent;

import java.util.Objects;

public class VoiceCommandStrategy extends AbstractInteractionStrategy {
    public VoiceCommandStrategy(DeviceGroup root, Dashboard dashboard) {
        super(root, dashboard);
    }

    @Override
    public boolean handleInput(String input) {
        if (Objects.equals(input, "Turn on TV living room button")) {
            // root.find(living room)
            // turn on TV
            // display update on dashboard
            return true;
        }
        return false;
    }
}
