package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class FactoryMaker {

    private static final Map<String, Supplier<UserInterInterfaceFactory>> USER_INTERFACE_FACTORIES = new HashMap<>();

    static {
        USER_INTERFACE_FACTORIES.put("RED", RedUserInterfaceFactory::new);
        USER_INTERFACE_FACTORIES.put("BLUE", BlueUserInterfaceFactory::new);
    }

    public static UserInterInterfaceFactory createFactor(String factoryType) {
        return Optional.ofNullable(USER_INTERFACE_FACTORIES.get(factoryType))
                .map(Supplier::get)
                .orElseThrow(() -> new IllegalArgumentException("User interface unavailable"));
    }
}
