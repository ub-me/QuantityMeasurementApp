package com.quantity;

public class QuantityMeasurementApp {

    // ✅ ENUM: All units with conversion to base (FEET)
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084); // 1 cm = 0.0328084 feet

        private final double toFeet;

        LengthUnit(double toFeet) {
            this.toFeet = toFeet;
        }

        // Convert to base unit (feet)
        public double toBase(double value) {
            return value * toFeet;
        }

        // Convert from base unit (feet)
        public double fromBase(double baseValue) {
            return baseValue / toFeet;
        }
    }

    // ✅ Quantity class (immutable value object)
    static class Quantity {
        private final double value;
        private final LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            if (unit == null)
                throw new IllegalArgumentException("Unit cannot be null");
            if (!Double.isFinite(value))
                throw new IllegalArgumentException("Invalid numeric value");

            this.value = value;
            this.unit = unit;
        }

        // ✅ UC5: Instance conversion
        public Quantity convertTo(LengthUnit targetUnit) {
            if (targetUnit == null)
                throw new IllegalArgumentException("Target unit cannot be null");

            double base = unit.toBase(value);
            double converted = targetUnit.fromBase(base);
            return new Quantity(converted, targetUnit);
        }

        // ✅ UC6: Addition
        public Quantity add(Quantity other) {
            if (other == null)
                throw new IllegalArgumentException("Other quantity cannot be null");

            double thisBase = this.unit.toBase(this.value);
            double otherBase = other.unit.toBase(other.value);

            double sumBase = thisBase + otherBase;

            double resultValue = this.unit.fromBase(sumBase);

            return new Quantity(resultValue, this.unit);
        }

        // ✅ Equality (UC1–UC4)
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;

            double thisBase = this.unit.toBase(this.value);
            double otherBase = other.unit.toBase(other.value);

            return Double.compare(thisBase, otherBase) == 0;
        }

        // ✅ For clean output
        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // ✅ UC5: Static conversion API
    public static double convert(double value, LengthUnit source, LengthUnit target) {

        if (source == null || target == null)
            throw new IllegalArgumentException("Units cannot be null");

        if (!Double.isFinite(value))
            throw new IllegalArgumentException("Invalid numeric value");

        double base = source.toBase(value);
        return target.fromBase(base);
    }

    // ✅ Demo: conversion (method overloading)
    public static void demonstrateLengthConversion(double value, LengthUnit from, LengthUnit to) {
        double result = convert(value, from, to);
        System.out.println(value + " " + from + " = " + result + " " + to);
    }

    public static void demonstrateLengthConversion(Quantity q, LengthUnit to) {
        Quantity result = q.convertTo(to);
        System.out.println(q + " = " + result);
    }

    // ✅ Demo: equality
    public static void demonstrateLengthEquality(Quantity q1, Quantity q2) {
        System.out.println(q1 + " == " + q2 + " ? " + q1.equals(q2));
    }

    // ✅ Demo: addition
    public static void demonstrateAddition(Quantity q1, Quantity q2) {
        Quantity result = q1.add(q2);
        System.out.println(q1 + " + " + q2 + " = " + result);
    }

    // ✅ MAIN METHOD (test everything)
    public static void main(String[] args) {

        System.out.println("=== Equality Tests ===");
        demonstrateLengthEquality(
                new Quantity(1.0, LengthUnit.FEET),
                new Quantity(12.0, LengthUnit.INCH)
        );

        System.out.println("\n=== Conversion Tests ===");
        demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCH);
        demonstrateLengthConversion(3.0, LengthUnit.YARDS, LengthUnit.FEET);
        demonstrateLengthConversion(36.0, LengthUnit.INCH, LengthUnit.YARDS);
        demonstrateLengthConversion(1.0, LengthUnit.CENTIMETERS, LengthUnit.INCH);

        System.out.println("\n=== Instance Conversion ===");
        demonstrateLengthConversion(
                new Quantity(2.0, LengthUnit.YARDS),
                LengthUnit.INCH
        );

        System.out.println("\n=== Addition Tests ===");
        demonstrateAddition(
                new Quantity(1.0, LengthUnit.FEET),
                new Quantity(12.0, LengthUnit.INCH)
        );

        demonstrateAddition(
                new Quantity(12.0, LengthUnit.INCH),
                new Quantity(1.0, LengthUnit.FEET)
        );

        demonstrateAddition(
                new Quantity(1.0, LengthUnit.YARDS),
                new Quantity(3.0, LengthUnit.FEET)
        );

        demonstrateAddition(
                new Quantity(2.54, LengthUnit.CENTIMETERS),
                new Quantity(1.0, LengthUnit.INCH)
        );
    }
}