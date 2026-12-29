// Program to calculate sine, cosine, and tangent for an angle in degrees using Math class
import java.util.Scanner;

class TrigonometricFunctions {
    // Method to convert degrees to radians and return {sine, cosine, tangent}
    public double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);
        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);
        double[] results = {sine, cosine, tangent};
        return results;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare tolerance for detecting undefined tangent (cos ~= 0)
        double zeroTolerance = 1e-12;
        int sineIndex = 0;
        int cosineIndex = 1;
        int tangentIndex = 2;

        // Take and validate angle input in degrees
        System.out.print("Enter an angle (in degrees): ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a numeric angle.");
            input.close();
            System.exit(0);
        }
        double angle = input.nextDouble();

        // Calculate trigonometric values
        TrigonometricFunctions trigCalculator = new TrigonometricFunctions();
        double[] results = trigCalculator.calculateTrigonometricFunctions(angle);

        // Display sine, cosine, and tangent
        System.out.printf("Angle: %.2f degrees%n", angle);
        System.out.printf("Sine: %.6f%n", results[sineIndex]);
        System.out.printf("Cosine: %.6f%n", results[cosineIndex]);
        if (Math.abs(results[cosineIndex]) < zeroTolerance) {
            System.out.println("Tangent: Undefined (cosine is zero)");
        } else {
            System.out.printf("Tangent: %.6f%n", results[tangentIndex]);
        }

        // Close the Scanner Object
        input.close();
    }
}
