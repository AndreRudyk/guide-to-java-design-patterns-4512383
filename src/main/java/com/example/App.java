package com.example;

public class App {

    public static void main(String[] args) {
        var light = new Light();
        Invoker invoker = new Invoker();
        invoker.addLightCommand(new IsLightOnCommand(light));
        invoker.addLightCommand(new TurnLightOn(light));
        invoker.addLightCommand(new IsLightOnCommand(light));
        invoker.addLightCommand(new TurnLightOff(light));
        invoker.addLightCommand(new IsLightOnCommand(light));
        invoker.executeAllCommands();
    }
}
