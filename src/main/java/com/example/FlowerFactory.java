package com.example;

import java.util.HashMap;
import java.util.Map;

public class FlowerFactory {

    private static final Map<String, Flower> cache = new HashMap<>();

    public static Flower createFlower(String name) {
        return cache.computeIfAbsent(name, Flower::new);
    }
}
