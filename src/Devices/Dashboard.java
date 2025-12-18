package Devices;

public class Dashboard implements Observer {
    private String latest_event;

    public Dashboard() {
        this.latest_event = "Initiated dashboard.";
    }

    public void notify(String event) {
        latest_event = event;
    }

    public String getLatestEvent() {
        return latest_event;
    }
}
