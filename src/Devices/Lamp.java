package Devices;

import Visitor.Visitor;

public class Lamp extends AbstractSmartComponent{
    public Lamp(String name) {
        super(name);
    }

    @Override
    public void turnOn() {
        System.out.println("Lamp is on");
        notifyObservers(this.name + " was turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("Lamp is off");
        notifyObservers(this.name + " was turned off");
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
