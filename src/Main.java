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

    public static double convert(double value, LengthUnit sourceUnit, LengthUnit targetUnit) {
        // Validation
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }
        if (sourceUnit == null || targetUnit == null) {
            throw new IllegalArgumentException("Units cannot be null");
        }

        // Step 1: Convert source → base unit (feet)
        double valueInFeet = value * sourceUnit.getConversionFactor();

        // Step 2: Convert base → target unit
        double result = valueInFeet / targetUnit.getConversionFactor();

        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        double inches = QuantityLength.convert(2, LengthUnit.FEET, LengthUnit.INCHES);
        System.out.println("2 feet = " + inches + " inches");

        double feet = QuantityLength.convert(100, LengthUnit.CENTIMETERS, LengthUnit.FEET);
        System.out.println("100 cm = " + feet + " feet");
    }
}