enum WeightUnit {
    KILOGRAM(1.0),
    GRAM(1.0 / 1000.0),
    POUND(0.453592);

    private final double factorToKg;

    WeightUnit(double factorToKg) {
        this.factorToKg = factorToKg;
    }

    // convert value → base unit (kg)
    public double toBase(double value) {
        return value * factorToKg;
    }

    // convert base unit (kg) → this unit
    public double fromBase(double baseValue) {
        return baseValue / factorToKg;
    }
}

class QuantityWeight {
    double value;
    WeightUnit unit;

    QuantityWeight(double value, WeightUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    // UC9: convert
    double convertTo(WeightUnit targetUnit) {
        double base = unit.toBase(value);
        return targetUnit.fromBase(base);
    }

    // UC9: equality check
    boolean equals(QuantityWeight other) {
        double thisBase = this.unit.toBase(this.value);
        double otherBase = other.unit.toBase(other.value);
        return Math.abs(thisBase - otherBase) < 0.0001;
    }

    // UC9: addition
    QuantityWeight add(QuantityWeight other, WeightUnit targetUnit) {
        double sumBase =
                this.unit.toBase(this.value) +
                        other.unit.toBase(other.value);

        double result = targetUnit.fromBase(sumBase);
        return new QuantityWeight(result, targetUnit);
    }
}

public class Main {
    public static void main(String[] args) {

        QuantityWeight w1 = new QuantityWeight(1000, WeightUnit.GRAM); // 1 kg
        QuantityWeight w2 = new QuantityWeight(1, WeightUnit.KILOGRAM);

        // Equality
        System.out.println("Equal? " + w1.equals(w2)); // true

        // Conversion
        System.out.println("1 kg in grams = " +
                w2.convertTo(WeightUnit.GRAM));

        // Addition
        QuantityWeight result = w1.add(w2, WeightUnit.KILOGRAM);
        System.out.println("Sum in kg = " + result.value);
    }
}