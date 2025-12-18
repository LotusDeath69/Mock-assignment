package Interactions;

import Devices.Dashboard;
import Devices.DeviceGroup;
import Devices.SmartComponent;

import java.util.HashMap;
import java.util.Map;

public class SystemHub {
    private Map<String, InteractionStrategy> strategies = new HashMap<>();
    private InteractionStrategy currentStrategy = null;
    private final String defaultStrategy = "TouchScreen";

    public SystemHub(DeviceGroup root, Dashboard dashboard) {
        this.register("Voice", new VoiceCommandStrategy(root, dashboard));
        this.register("TouchScreen", new TouchScreenStrategy(root, dashboard));

        this.switchStrategy(defaultStrategy); // default strategy
    }

    public void register(String name, InteractionStrategy strategy) {
        strategies.put(name, strategy);
    }

    public void handleInput(String input) {
        if (currentStrategy != null) {
            currentStrategy.handleInput(input);
        }
    }

    public void switchStrategy(String name) {
        this.currentStrategy = strategies.get(name);
        if (currentStrategy == null) {
            this.switchStrategy(defaultStrategy);
            System.out.println("No such strategy: " + name + "\n Switching back to default strategy (Touch Screen)");
        }
    }

}
