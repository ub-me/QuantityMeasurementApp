package com.quantity;

public class QuantityMeasurementApp {

    // ✅ Updated Enum (ONLY CHANGE IN UC4)
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084); // converted to feet

        private final double toFeet;

        LengthUnit(double toFeet) {
            this.toFeet = toFeet;
        }

        public double toBase(double value) {
            return value * toFeet;
        }
    }

    // ✅ SAME as UC3 (no changes)
    static class Quantity {
        private final double value;
        private final LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj) return true;

            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;

            double thisInFeet = this.unit.toBase(this.value);
            double otherInFeet = other.unit.toBase(other.value);

            return Double.compare(thisInFeet, otherInFeet) == 0;
        }
    }

    public static void main(String[] args) {

        // Yard to Feet
        System.out.println(new Quantity(1.0, LengthUnit.YARDS)
                .equals(new Quantity(3.0, LengthUnit.FEET)));

        // Yard to Inches
        System.out.println(new Quantity(1.0, LengthUnit.YARDS)
                .equals(new Quantity(36.0, LengthUnit.INCH)));

        // CM to Inches
        System.out.println(new Quantity(1.0, LengthUnit.CENTIMETERS)
                .equals(new Quantity(0.393701, LengthUnit.INCH)));

        // Same unit
        System.out.println(new Quantity(2.0, LengthUnit.YARDS)
                .equals(new Quantity(2.0, LengthUnit.YARDS)));
    }
}