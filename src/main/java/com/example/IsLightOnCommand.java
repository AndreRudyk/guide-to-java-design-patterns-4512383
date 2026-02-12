package com.example;

public class IsLightOnCommand implements Command {

    private final Light light;

    public IsLightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.isOn();
    }
}
