package com.quantity;

public class QuantityMeasurementApp {

    // ✅ ENUM (conversion relative to FEET as base unit)
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084); // 1 cm = 0.0328084 feet

        private final double toFeet;

        LengthUnit(double toFeet) {
            this.toFeet = toFeet;
        }

        public double toBase(double value) {
            return value * toFeet;
        }

        public double fromBase(double baseValue) {
            return baseValue / toFeet;
        }
    }

    // ✅ QUANTITY CLASS (IMMUTABLE)
    static class Quantity {
        private final double value;
        private final LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            if (unit == null)
                throw new IllegalArgumentException("Unit cannot be null");

            if (!Double.isFinite(value))
                throw new IllegalArgumentException("Invalid value");

            this.value = value;
            this.unit = unit;
        }

        // ✅ PRIVATE HELPER (DRY)
        private static double addBase(double v1, LengthUnit u1, double v2, LengthUnit u2) {
            return u1.toBase(v1) + u2.toBase(v2);
        }

        // ✅ UC5: Convert instance
        public Quantity convertTo(LengthUnit targetUnit) {
            if (targetUnit == null)
                throw new IllegalArgumentException("Target unit cannot be null");

            double base = unit.toBase(value);
            double converted = targetUnit.fromBase(base);

            return new Quantity(converted, targetUnit);
        }

        // ✅ UC6: Add (result in first operand unit)
        public Quantity add(Quantity other) {
            if (other == null)
                throw new IllegalArgumentException("Other cannot be null");

            double sumBase = addBase(this.value, this.unit, other.value, other.unit);
            double result = this.unit.fromBase(sumBase);

            return new Quantity(result, this.unit);
        }

        // ✅ UC7: Add with TARGET UNIT
        public Quantity add(Quantity other, LengthUnit targetUnit) {
            if (other == null || targetUnit == null)
                throw new IllegalArgumentException("Invalid input");

            double sumBase = addBase(this.value, this.unit, other.value, other.unit);
            double result = targetUnit.fromBase(sumBase);

            return new Quantity(result, targetUnit);
        }

        // ✅ UC1–UC4: Equality
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;

            double thisBase = this.unit.toBase(this.value);
            double otherBase = other.unit.toBase(other.value);

            return Double.compare(thisBase, otherBase) == 0;
        }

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
            throw new IllegalArgumentException("Invalid value");

        double base = source.toBase(value);
        return target.fromBase(base);
    }

    // ✅ DEMO METHODS
    public static void demonstrateEquality(Quantity q1, Quantity q2) {
        System.out.println(q1 + " == " + q2 + " → " + q1.equals(q2));
    }

    public static void demonstrateConversion(double value, LengthUnit from, LengthUnit to) {
        System.out.println(value + " " + from + " = " + convert(value, from, to) + " " + to);
    }

    public static void demonstrateAddition(Quantity q1, Quantity q2) {
        System.out.println(q1 + " + " + q2 + " = " + q1.add(q2));
    }

    public static void demonstrateAddition(Quantity q1, Quantity q2, LengthUnit target) {
        System.out.println(q1 + " + " + q2 + " = " + q1.add(q2, target));
    }

    // ✅ MAIN METHOD
    public static void main(String[] args) {

        System.out.println("=== UC1–UC4 Equality ===");
        demonstrateEquality(
                new Quantity(1.0, LengthUnit.FEET),
                new Quantity(12.0, LengthUnit.INCH)
        );

        System.out.println("\n=== UC5 Conversion ===");
        demonstrateConversion(1.0, LengthUnit.FEET, LengthUnit.INCH);
        demonstrateConversion(3.0, LengthUnit.YARDS, LengthUnit.FEET);
        demonstrateConversion(36.0, LengthUnit.INCH, LengthUnit.YARDS);
        demonstrateConversion(2.54, LengthUnit.CENTIMETERS, LengthUnit.INCH);

        System.out.println("\n=== UC6 Addition ===");
        demonstrateAddition(
                new Quantity(1.0, LengthUnit.FEET),
                new Quantity(12.0, LengthUnit.INCH)
        );

        demonstrateAddition(
                new Quantity(12.0, LengthUnit.INCH),
                new Quantity(1.0, LengthUnit.FEET)
        );

        System.out.println("\n=== UC7 Addition (Target Unit) ===");

        demonstrateAddition(
                new Quantity(1.0, LengthUnit.FEET),
                new Quantity(12.0, LengthUnit.INCH),
                LengthUnit.FEET
        );

        demonstrateAddition(
                new Quantity(1.0, LengthUnit.FEET),
                new Quantity(12.0, LengthUnit.INCH),
                LengthUnit.INCH
        );

        demonstrateAddition(
                new Quantity(1.0, LengthUnit.FEET),
                new Quantity(12.0, LengthUnit.INCH),
                LengthUnit.YARDS
        );

        demonstrateAddition(
                new Quantity(36.0, LengthUnit.INCH),
                new Quantity(1.0, LengthUnit.YARDS),
                LengthUnit.FEET
        );

        demonstrateAddition(
                new Quantity(2.54, LengthUnit.CENTIMETERS),
                new Quantity(1.0, LengthUnit.INCH),
                LengthUnit.CENTIMETERS
        );
    }
}