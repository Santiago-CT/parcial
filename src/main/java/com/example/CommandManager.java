package com.example;

import java.util.ArrayList;

public class CommandManager {
    ArrayList<ICommandFigura> commands;

    public ICommandFigura getCommand() {
        return commands.isEmpty() ? null : commands.get(0);
    }
    public void registerCommand(ICommandFigura command) {
        commands.add(command);
    }
}
