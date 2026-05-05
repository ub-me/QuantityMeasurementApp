package com.quantity;

public enum LengthUnit {
    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(1.0 / 30.48);

    private final double factor;

    LengthUnit(double factor) {
        this.factor = factor;
    }

    public double toBase(double value) {
        return value * factor; // convert to feet
    }

    public double fromBase(double baseValue) {
        return baseValue / factor; // convert from feet
    }
}