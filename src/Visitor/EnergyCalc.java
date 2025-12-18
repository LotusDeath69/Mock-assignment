package Visitor;

import Devices.*;

public class EnergyCalc implements Visitor {
    private int total_energy = 0;

    public int getTotal_energy() {
        return total_energy;
    }

    @Override
    public void visit(Lamp component) {
        total_energy += 10;
    }

    @Override
    public void visit(TV component) {
        total_energy += 50;
    }

    @Override
    public void visit(DeviceGroup group) {
        for (SmartComponent child : group) {
            child.accept(this);
        }
    }
}
