public class QuantityMeasurementApp {

    // ✅ Generic Equality
    public static <U extends IMeasurable> void demonstrateEquality(
            Quantity<U> q1, Quantity<U> q2) {

        System.out.println("Comparing: " + q1 + " and " + q2);
        System.out.println("Result: " + q1.equals(q2));
        System.out.println();
    }

    // ✅ Generic Conversion
    public static <U extends IMeasurable> void demonstrateConversion(
            Quantity<U> q, U targetUnit) {

        System.out.println("Converting: " + q);
        System.out.println("Result: " + q.convertTo(targetUnit));
        System.out.println();
    }

    // ✅ Generic Addition
    public static <U extends IMeasurable> void demonstrateAddition(
            Quantity<U> q1, Quantity<U> q2, U targetUnit) {

        System.out.println("Adding: " + q1 + " + " + q2);
        System.out.println("Result: " + q1.add(q2, targetUnit));
        System.out.println();
    }

    // ✅ MAIN METHOD (UC10 + UC11 TESTING)
    public static void main(String[] args) {

        // 🔹 LENGTH
        Quantity<LengthUnit> l1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> l2 = new Quantity<>(12.0, LengthUnit.INCHES);

        demonstrateEquality(l1, l2);
        demonstrateConversion(l1, LengthUnit.INCHES);
        demonstrateAddition(l1, l2, LengthUnit.FEET);

        // 🔹 WEIGHT
        Quantity<WeightUnit> w1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(1000.0, WeightUnit.GRAM);

        demonstrateEquality(w1, w2);
        demonstrateConversion(w1, WeightUnit.GRAM);
        demonstrateAddition(w1, w2, WeightUnit.KILOGRAM);

        // 🔹 VOLUME (UC11)
        Quantity<VolumeUnit> v1 = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> v2 = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> v3 = new Quantity<>(1.0, VolumeUnit.GALLON);

        demonstrateEquality(v1, v2);
        demonstrateConversion(v1, VolumeUnit.MILLILITRE);
        demonstrateAddition(v1, v2, VolumeUnit.LITRE);

        // Extra test
        demonstrateAddition(v1, v3, VolumeUnit.MILLILITRE);
        // 🔹 SUBTRACTION (UC12)
        System.out.println("----- SUBTRACTION -----");
        System.out.println(l1.subtract(l2));   // length
        System.out.println(w1.subtract(w2));   // weight
        System.out.println(v1.subtract(v2));   // volume

// 🔹 DIVISION (UC12)
        System.out.println("----- DIVISION -----");
        System.out.println(l1.divide(l2));
        System.out.println(w1.divide(w2));
        System.out.println(v1.divide(v2));

    }
}