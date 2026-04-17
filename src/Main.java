// Generic Quantity Length class
class QuantityLength {
    double value;
    String unit;

    QuantityLength(double value, String unit) {
        this.value = value;
        this.unit = unit;
    }

    // Convert to base unit (feet)
    double toFeet() {
        if (unit.equals("feet")) {
            return value;
        } else if (unit.equals("inches")) {
            return value / 12.0;
        } else {
            throw new IllegalArgumentException("Invalid unit");
        }
    }

    // Equality check
    boolean equals(QuantityLength other) {
        return this.toFeet() == other.toFeet();
    }
}

public class Quantity_Measurement_App {

    public static void main(String[] args) {

        // Create quantities
        QuantityLength q1 = new QuantityLength(1, "feet");
        QuantityLength q2 = new QuantityLength(12, "inches");

        // Compare
        boolean result = q1.equals(q2);

        System.out.println("Are quantities equal? " + result);
    }
}