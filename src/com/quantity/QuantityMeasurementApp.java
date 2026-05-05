package com.quantity;

public class QuantityMeasurementApp {

    public static double convert(double value, LengthUnit from, LengthUnit to) {
        if (from == null || to == null)
            throw new IllegalArgumentException("Units cannot be null");

        if (!Double.isFinite(value))
            throw new IllegalArgumentException("Invalid value");

        double base = from.convertToBaseUnit(value);
        return to.convertFromBaseUnit(base);
    }

    public static void main(String[] args) {

        System.out.println("=== UC8 FINAL OUTPUT ===");

        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);

        // ✅ Equality
        System.out.println(q1.equals(q2)); // true

        // ✅ Conversion
        System.out.println(q1.convertTo(LengthUnit.INCH));

        // ✅ Addition UC6
        System.out.println(q1.add(q2));

        // ✅ Addition UC7
        System.out.println(q1.add(q2, LengthUnit.YARDS));

        // More tests
        System.out.println(
                new Quantity(36.0, LengthUnit.INCH)
                        .equals(new Quantity(1.0, LengthUnit.YARDS))
        );
    }
}