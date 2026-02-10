package com.example;

public class Circle implements Shape {

    private final Color color;

    public Circle(Color color) {
        this.color = color;
    }

    @Override
    public void getType() {
        this.color.get();
        System.out.println("Circle");
    }
}
