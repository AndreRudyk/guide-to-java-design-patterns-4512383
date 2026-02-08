package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class VendingMachine {

    private static final Map<String, Supplier<Snack>> SNACKS = new HashMap<>();

    static {
        SNACKS.put("Chips", Chips::new);
        SNACKS.put("ChocolateBar", ChocolateBar::new);
        SNACKS.put("Drink", Drink::new);
    }

    Snack getSnack(String snackType) {
        return Optional.ofNullable(SNACKS.get(snackType))
                .map(Supplier::get)
                .orElseThrow(() ->
                        new IllegalArgumentException("Sorry, this snack is unavailable.")
                );
    }
}
