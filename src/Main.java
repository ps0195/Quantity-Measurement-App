// Enum for units
enum LengthUnit {
    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CM(0.0328084);

    double toFeetFactor;

    LengthUnit(double factor) {
        this.toFeetFactor = factor;
    }
}

// Quantity class
class QuantityLength {
    double value;
    LengthUnit unit;

    QuantityLength(double value, LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    double toFeet() {
        return value * unit.toFeetFactor;
    }

    boolean equals(QuantityLength other) {
        return this.toFeet() == other.toFeet();
    }
}

public class Main {
    public static void main(String[] args) {

        QuantityLength q1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12, LengthUnit.INCHES);

        QuantityLength q3 = new QuantityLength(1, LengthUnit.YARDS);
        QuantityLength q4 = new QuantityLength(3, LengthUnit.FEET);

        QuantityLength q5 = new QuantityLength(30.48, LengthUnit.CM);

        System.out.println("Feet vs Inches: " + q1.equals(q2));
        System.out.println("Yards vs Feet: " + q3.equals(q4));
        System.out.println("Feet vs CM: " + q1.equals(q5));
    }
}