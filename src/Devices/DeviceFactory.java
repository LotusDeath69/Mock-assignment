package Devices;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class DeviceFactory {
    private final Map<String, Supplier<SmartComponent>> registry = new HashMap<>();

    public DeviceFactory() {
        registry.put("TV", () -> new TV(""));
        registry.put("Lamp", () -> new Lamp(""));
    }

    public SmartComponent createSmartComponent(String type, String name) {
        Supplier<SmartComponent> maker = registry.get(type);
        if (maker != null) {
            SmartComponent component = maker.get();
            component.changeName(name);
            return component;
        } else {
            throw new IllegalArgumentException("No such component: " + name);
        }
    }

    public void registerDevice(String type, Supplier<SmartComponent> creator) {
        registry.put(type, creator);
    }
}
