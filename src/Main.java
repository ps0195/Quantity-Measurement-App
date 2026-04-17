// Feet class
class Feet {
    double value;

    Feet(double value) {
        this.value = value;
    }

    boolean equals(Feet other) {
        return this.value == other.value;
    }
}

// Inches class
class Inches {
    double value;

    Inches(double value) {
        this.value = value;
    }

    boolean equals(Inches other) {
        return this.value == other.value;
    }
}

public class QuantityMeasurementApp {

    // Static method for Feet comparison
    public static boolean compareFeet(double v1, double v2) {
        Feet f1 = new Feet(v1);
        Feet f2 = new Feet(v2);
        return f1.equals(f2);
    }

    // Static method for Inches comparison
    public static boolean compareInches(double v1, double v2) {
        Inches i1 = new Inches(v1);
        Inches i2 = new Inches(v2);
        return i1.equals(i2);
    }

    public static void main(String[] args) {

        // Hard-coded values
        double feet1 = 10.0;
        double feet2 = 10.0;

        double inches1 = 12.0;
        double inches2 = 12.0;

        // Compare
        System.out.println("Feet Equal? " + compareFeet(feet1, feet2));
        System.out.println("Inches Equal? " + compareInches(inches1, inches2));
    }
}