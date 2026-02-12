package com.example;

import java.util.ArrayList;
import java.util.List;

public class Invoker {

    private final List<Command> commands = new ArrayList<>();

    public void addLightCommand(Command command) {
        this.commands.add(command);
    }

    public void executeAllCommands() {
        this.commands.forEach(Command::execute);
        this.commands.clear();
    }
}
