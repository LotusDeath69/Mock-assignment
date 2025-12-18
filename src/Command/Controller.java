package Command;

import java.util.ArrayList;

public class Controller {
    private ArrayList<Command> queue = new ArrayList<>();

    public void addCommand(Command command) {
        queue.add(command);
    }

    public void execute(int index) {
        Command command = queue.get(index);
        command.execute();
        queue.remove(index);
    }

    public void execute() {
        for (Command command : queue) {
            command.execute();
        }
        queue.clear();
    }
}
