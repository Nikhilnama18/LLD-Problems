package org.nikhil.enums;

import java.util.concurrent.ThreadLocalRandom;

public enum VehicleType {
    BIKE(1),
    CAR(2),
    TRUCK(3);

    private final int value;

    private static final VehicleType[] VALUES = VehicleType.values();

    VehicleType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static VehicleType getRandomType() {
        return VALUES[ThreadLocalRandom.current().nextInt(VALUES.length)];
    }

}

