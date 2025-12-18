package Visitor;

import Devices.DeviceGroup;
import Devices.Lamp;
import Devices.SmartComponent;
import Devices.TV;

public interface Visitor {
    void visit(Lamp component);
    void visit(TV component);
    void visit(DeviceGroup group);
}
