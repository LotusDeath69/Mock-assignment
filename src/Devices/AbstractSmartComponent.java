package Devices;

import Visitor.Visitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public abstract class AbstractSmartComponent implements SmartComponent {
    protected String name;
    private ArrayList<Observer> observers = new ArrayList<>();

    public AbstractSmartComponent(String name) {
        this.name = name;
    }

    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer o : observers) {
            o.notify(message);
        }
    }

    @Override
    public void changeName(String name) {
        this.name = name;
    }

    @Override
    public String getName(){
        return name;
    }

    @Override
    public Iterator<SmartComponent> iterator() {
        return Collections.emptyIterator();
    }


}
