public class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    // 🔹 ENUM for operations (UC13)
    private enum ArithmeticOperation {
        ADD {
            public double apply(double a, double b) { return a + b; }
        },
        SUBTRACT {
            public double apply(double a, double b) { return a - b; }
        },
        DIVIDE {
            public double apply(double a, double b) {
                if (b == 0) throw new ArithmeticException("Division by zero");
                return a / b;
            }
        };

        public abstract double apply(double a, double b);
    }

    // 🔹 Constructor
    public Quantity(double value, U unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    // 🔹 Convert to another unit
    public Quantity<U> convertTo(U targetUnit) {
        double baseValue = unit.convertToBaseUnit(value);
        double converted = targetUnit.convertFromBaseUnit(baseValue);
        return new Quantity<>(converted, targetUnit);
    }

    // ================= UC13 HELPERS =================

    // ✅ Validation helper
    private void validateArithmeticOperands(Quantity<U> other, U targetUnit, boolean checkTarget) {

        if (other == null) {
            throw new IllegalArgumentException("Null quantity");
        }

        if (!this.unit.getClass().equals(other.unit.getClass())) {
            throw new IllegalArgumentException("Different categories");
        }

        if (!Double.isFinite(this.value) || !Double.isFinite(other.value)) {
            throw new IllegalArgumentException("Invalid numeric value");
        }

        if (checkTarget && targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
    }

    // ✅ Core arithmetic helper
    private double performBaseArithmetic(Quantity<U> other, ArithmeticOperation op) {

        double base1 = this.unit.convertToBaseUnit(this.value);
        double base2 = other.unit.convertToBaseUnit(other.value);

        return op.apply(base1, base2);
    }

    // ================= OPERATIONS =================

    // 🔹 ADD
    public Quantity<U> add(Quantity<U> other) {
        return add(other, this.unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);

        double resultBase = performBaseArithmetic(other, ArithmeticOperation.ADD);
        double result = targetUnit.convertFromBaseUnit(resultBase);

        return new Quantity<>(Math.round(result * 100.0) / 100.0, targetUnit);
    }

    // 🔹 SUBTRACT
    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, this.unit);
    }

    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);

        double resultBase = performBaseArithmetic(other, ArithmeticOperation.SUBTRACT);
        double result = targetUnit.convertFromBaseUnit(resultBase);

        return new Quantity<>(Math.round(result * 100.0) / 100.0, targetUnit);
    }

    // 🔹 DIVIDE
    public double divide(Quantity<U> other) {
        validateArithmeticOperands(other, null, false);

        return performBaseArithmetic(other, ArithmeticOperation.DIVIDE);
    }

    // ================= OTHER METHODS =================

    // 🔹 Equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Quantity<?> other)) return false;

        if (!this.unit.getClass().equals(other.unit.getClass())) return false;

        double base1 = this.unit.convertToBaseUnit(this.value);
        double base2 = ((IMeasurable) other.unit).convertToBaseUnit(other.value);

        return Math.abs(base1 - base2) < 0.0001;
    }

    // 🔹 toString
    @Override
    public String toString() {
        return value + " " + unit;
    }
}