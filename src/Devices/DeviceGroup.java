package Devices;

import Visitor.Visitor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

public class DeviceGroup extends AbstractSmartComponent {
    private ArrayList<SmartComponent> devices = new ArrayList<>();

    public DeviceGroup(String name) {
        super(name);
    }

    public void addDevice(SmartComponent device) {
        devices.add(device);
    }
    public void removeDevice(SmartComponent device) {
        devices.remove(device);
    }

    public SmartComponent getDevice(int index) {
        return devices.get(index);
    }

    public SmartComponent getDevice(String name) {
        for (SmartComponent device : devices) {
            if (Objects.equals(device.getName(), name)) {
                return device;
            }
        }
        return null;
    }

    @Override
    public void turnOff() {
        for (SmartComponent device : devices) {
            device.turnOff();
        }
        notifyObservers("Group [" + name + "] turned off");
    }

    @Override
    public void turnOn() {
        for (SmartComponent device : devices) {
            device.turnOn();
        }
        notifyObservers("Group [" + name + "] turned on");
    }

    @Override
    public Iterator<SmartComponent> iterator() {
        ArrayList<SmartComponent> allDevices = new ArrayList<>();
        collectDevices(this, allDevices);

        return allDevices.iterator();
    }

    private void collectDevices(SmartComponent current, ArrayList<SmartComponent> list) {
        if (current instanceof DeviceGroup) {
            DeviceGroup group = (DeviceGroup) current;
            for (SmartComponent child : group.devices) {
                collectDevices(child, list);
            }
        } else {
            list.add(current);
        }
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
