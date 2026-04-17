public class QuantityMeasurementApp {

    // Method to compare two values in feet
    public boolean areEqual(double value1, double value2) {
        return value1 == value2;
    }

    public static void main(String[] args) {

        QuantityMeasurementApp app = new QuantityMeasurementApp();

        double feet1 = 10.0;
        double feet2 = 10.0;

        boolean result = app.areEqual(feet1, feet2);

        System.out.println("Are both values equal? " + result);
    }
}