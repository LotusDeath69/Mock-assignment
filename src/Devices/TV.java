package Devices;

import Visitor.Visitor;

public class TV extends AbstractSmartComponent {
    public TV(String name) {
       super(name);
    }

    @Override
    public void turnOn() {
        System.out.println("TV " + name + " turned on");
        notifyObservers(this.name + " was turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("TV " + name + " turned off");
        notifyObservers(this.name + " was turned off");
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

}
