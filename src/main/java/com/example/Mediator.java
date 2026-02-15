package com.example;

public class Mediator {

    private final TrafficLight trafficLight;

    private final PedestrianCrossingLight pedestrianCrossingLight;

    public Mediator(TrafficLight trafficLight, PedestrianCrossingLight pedestrianCrossingLight) {
        this.trafficLight = trafficLight;
        this.pedestrianCrossingLight = pedestrianCrossingLight;
    }

    public void changeToRed() {
        trafficLight.changeToRed();
        pedestrianCrossingLight.changeToGreen();
    }

    public void changeToAmber() {
        trafficLight.changeToAmber();
    }

    public void changeToGreen() {
        trafficLight.changeToGreen();
        pedestrianCrossingLight.changeToRed();
    }
}
