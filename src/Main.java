enum LengthUnit {
    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(1.0 / 30.48);

    private final double conversionFactor; // relative to feet

    LengthUnit(double factor) {
        this.conversionFactor = factor;
    }

    public double getConversionFactor() {
        return conversionFactor;
    }
}

class QuantityLength {
    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public LengthUnit getUnit() {
        return unit;
    }

    // Convert to base unit (feet)
    private double toFeet() {
        return value * unit.getConversionFactor();
    }

    // UC7: Add with explicit target unit
    public static QuantityLength add(QuantityLength l1, QuantityLength l2, LengthUnit targetUnit) {
        // Validation
        if (l1 == null || l2 == null) {
            throw new IllegalArgumentException("Lengths cannot be null");
        }
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        // Step 1: Convert both → feet
        double feet1 = l1.toFeet();
        double feet2 = l2.toFeet();

        // Step 2: Add
        double sumFeet = feet1 + feet2;

        // Step 3: Convert → target unit
        double resultValue = sumFeet / targetUnit.getConversionFactor();

        return new QuantityLength(resultValue, targetUnit);
    }
}

public class Main {
    public static void main(String[] args) {
        QuantityLength l1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12, LengthUnit.INCHES);

        // Result in yards
        QuantityLength result = QuantityLength.add(l1, l2, LengthUnit.YARDS);

        System.out.println("Result: " + result.getValue() + " " + result.getUnit());
    }
}