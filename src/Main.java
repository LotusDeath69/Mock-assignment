import Devices.Dashboard;
import Devices.DeviceFactory;
import Devices.DeviceGroup;
import Devices.SmartComponent;
import Interactions.SystemHub;
import Visitor.EnergyCalc;

public class Main {
    public static void main(String[] args) {
        DeviceFactory deviceFactory = new DeviceFactory();

        DeviceGroup livingRoom =  new DeviceGroup("Living Room");
        SmartComponent lamp = deviceFactory.createSmartComponent("Lamp", "Table Lamp");
        SmartComponent TV = deviceFactory.createSmartComponent("TV", "Roku TV");
        livingRoom.addDevice(TV);
        livingRoom.addDevice(lamp);

        SmartComponent bedroomLamp =  deviceFactory.createSmartComponent("Lamp", "Bed Lamp");
        SmartComponent TV2 = deviceFactory.createSmartComponent("TV", "Samsung TV");
        DeviceGroup bedroom = new DeviceGroup("Bed Room");
        bedroom.addDevice(TV2);
        bedroom.addDevice(bedroomLamp);

        DeviceGroup root = new DeviceGroup("Root");
        root.addDevice(livingRoom);
        root.addDevice(bedroom);

        Dashboard dashboard = new Dashboard();
        for (SmartComponent device : root) {
            device.addObserver(dashboard);
        }

        SystemHub systemHub = new SystemHub(root, dashboard);
        systemHub.handleInput("Turn living room TV on, etc....");
        systemHub.switchStrategy("Voice");


        EnergyCalc energyCalc = new EnergyCalc();
        root.accept(energyCalc);
        System.out.println(energyCalc.getTotal_energy());
    }
}