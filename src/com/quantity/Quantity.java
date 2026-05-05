package com.quantity;

public class Quantity {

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

    // ✅ UC5: Convert
    public Quantity convertTo(LengthUnit targetUnit) {
        if (targetUnit == null)
            throw new IllegalArgumentException("Target unit cannot be null");

        double base = unit.convertToBaseUnit(value);
        double converted = targetUnit.convertFromBaseUnit(base);

        return new Quantity(converted, targetUnit);
    }

    // ✅ PRIVATE HELPER (DRY)
    private static double addBase(Quantity q1, Quantity q2) {
        return q1.unit.convertToBaseUnit(q1.value)
                + q2.unit.convertToBaseUnit(q2.value);
    }

    // ✅ UC6
    public Quantity add(Quantity other) {
        if (other == null)
            throw new IllegalArgumentException("Other cannot be null");

        double sumBase = addBase(this, other);
        double result = this.unit.convertFromBaseUnit(sumBase);

        return new Quantity(result, this.unit);
    }

    // ✅ UC7
    public Quantity add(Quantity other, LengthUnit targetUnit) {
        if (other == null || targetUnit == null)
            throw new IllegalArgumentException("Invalid input");

        double sumBase = addBase(this, other);
        double result = targetUnit.convertFromBaseUnit(sumBase);

        return new Quantity(result, targetUnit);
    }

    // ✅ UC1–UC4
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Quantity other = (Quantity) obj;

        double thisBase = unit.convertToBaseUnit(value);
        double otherBase = other.unit.convertToBaseUnit(other.value);

        return Double.compare(thisBase, otherBase) == 0;
    }

    @Override
    public String toString() {
        return value + " " + unit;
    }
}