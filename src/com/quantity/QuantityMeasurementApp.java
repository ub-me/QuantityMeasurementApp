package com.quantity;

public class QuantityMeasurementApp {

    public static void main(String[] args) {

        // ===== LENGTH =====
        QuantityLength l1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12, LengthUnit.INCHES);

        System.out.println("Length Equality: " + l1.equals(l2));

        System.out.println("Convert: " + l1.convertTo(LengthUnit.INCHES));

        System.out.println("Add: " + l1.add(l2));
        System.out.println("Add (Yards): " + l1.add(l2, LengthUnit.YARDS));

        // ===== WEIGHT =====
        QuantityWeight w1 = new QuantityWeight(1, WeightUnit.KILOGRAM);
        QuantityWeight w2 = new QuantityWeight(1000, WeightUnit.GRAM);

        System.out.println("\nWeight Equality: " + w1.equals(w2));

        System.out.println("Convert: " + w1.convertTo(WeightUnit.POUND));

        System.out.println("Add: " + w1.add(w2));
        System.out.println("Add (Pounds): " + w1.add(w2, WeightUnit.POUND));
    }
}