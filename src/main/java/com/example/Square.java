package com.example;

public class Square implements Shape {

    private final Color color;

    public Square(Color color) {
        this.color = color;
    }

    @Override
    public void getType() {
        this.color.get();
        System.out.println("Square");
    }
}
