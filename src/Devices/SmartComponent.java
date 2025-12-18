package Devices;

import Visitor.EnergyCalc;
import Visitor.Visitor;

public interface SmartComponent extends Iterable<SmartComponent>{
    void turnOn();
    void turnOff();
    String getName();
    void changeName(String name);
    void addObserver(Observer o);
    void notifyObservers(String message);
    void accept(Visitor visitor);
}
