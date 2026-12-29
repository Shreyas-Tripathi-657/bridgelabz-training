// Program to check if 3 points are collinear using both slope and area-of-triangle methods
import java.util.Scanner;

class CollinearPoints {
    // Method to check collinearity using slopes AB, BC, and AC (handles vertical lines cleanly)
    public boolean areCollinearBySlope(double x1, double y1, double x2, double y2, double x3, double y3) {
        double tolerance = 1e-9;
        double dxAB = x2 - x1;
        double dxBC = x3 - x2;
        double dxAC = x3 - x1;

        boolean verticalAB = Math.abs(dxAB) < tolerance;
        boolean verticalBC = Math.abs(dxBC) < tolerance;
        boolean verticalAC = Math.abs(dxAC) < tolerance;

        // If all segments are vertical, the 3 points share the same x-coordinate and are collinear
        if (verticalAB && verticalBC && verticalAC) {
            return true;
        }
        // If only one or two segments are vertical, they cannot be collinear
        if (verticalAB || verticalBC || verticalAC) {
            return false;
        }

        // Compute slopes (corrected BC denominator: x3 - x2)
        double slopeAB = (y2 - y1) / dxAB;
        double slopeBC = (y3 - y2) / dxBC;
        double slopeAC = (y3 - y1) / dxAC;

        return Math.abs(slopeAB - slopeBC) < tolerance && Math.abs(slopeBC - slopeAC) < tolerance;
    }

    // Method to check collinearity using the area of triangle formula
    public boolean areCollinearByArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        double tolerance = 1e-9;
        double half = 0.5;
        double area = half * Math.abs(x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
        return area < tolerance;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);
        String[] labels = {"x1", "y1", "x2", "y2", "x3", "y3"};
        double[] coords = new double[labels.length];

        // Take and validate 3 points (sample test: A(2, 4), B(4, 6), C(6, 8))
        System.out.println("Enter coordinates for 3 points (sample collinear test: 2 4, 4 6, 6 8):");
        for (int i = 0; i < coords.length; i++) {
            System.out.print("Enter " + labels[i] + ": ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Please enter a numeric coordinate.");
                input.next();
                i--;
                continue;
            }
            coords[i] = input.nextDouble();
        }

        double x1 = coords[0];
        double y1 = coords[1];
        double x2 = coords[2];
        double y2 = coords[3];
        double x3 = coords[4];
        double y3 = coords[5];

        // Check collinearity using both methods
        CollinearPoints checker = new CollinearPoints();
        boolean collinearBySlope = checker.areCollinearBySlope(x1, y1, x2, y2, x3, y3);
        boolean collinearByArea = checker.areCollinearByArea(x1, y1, x2, y2, x3, y3);

        // Display results
        System.out.println("Collinear using Slope Formula: " + collinearBySlope);
        System.out.println("Collinear using Area of Triangle Formula: " + collinearByArea);

        // Close the Scanner Object
        input.close();
    }
}
