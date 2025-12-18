package Interactions;

import Devices.Dashboard;
import Devices.DeviceGroup;
import Devices.SmartComponent;

public abstract class AbstractInteractionStrategy implements InteractionStrategy {
    protected SmartComponent root;
    protected Dashboard dashboard;
    public AbstractInteractionStrategy(DeviceGroup root, Dashboard dashboard) {
        this.root = root;
        this.dashboard = dashboard;
    }

    protected SmartComponent findDevice(String name) {
        for (SmartComponent device : root) {
            if (device.toString().contains(name)) {
                return device;
            }
        } return null;
    }
}
