// UC8 Simple Java Program

enum LengthUnit {
    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(1.0 / 30.48);

    private final double factorToFeet;

    LengthUnit(double factorToFeet) {
        this.factorToFeet = factorToFeet;
    }

    // convert value → base unit (feet)
    public double toBase(double value) {
        return value * factorToFeet;
    }

    // convert base unit (feet) → this unit
    public double fromBase(double baseValue) {
        return baseValue / factorToFeet;
    }
}

class QuantityLength {
    double value;
    LengthUnit unit;

    QuantityLength(double value, LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    // convert to another unit
    double convertTo(LengthUnit targetUnit) {
        double base = unit.toBase(value);
        return targetUnit.fromBase(base);
    }

    // add two lengths with target unit
    QuantityLength add(QuantityLength other, LengthUnit targetUnit) {
        double sumBase =
                this.unit.toBase(this.value) +
                        other.unit.toBase(other.value);

        double result = targetUnit.fromBase(sumBase);
        return new QuantityLength(result, targetUnit);
    }
}

public class Main {
    public static void main(String[] args) {
        QuantityLength l1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12, LengthUnit.INCHES);

        // Conversion
        System.out.println("1 foot in inches = " + l1.convertTo(LengthUnit.INCHES));

        // Addition with target unit
        QuantityLength result = l1.add(l2, LengthUnit.YARDS);
        System.out.println("Result in yards = " + result.value);
    }
}