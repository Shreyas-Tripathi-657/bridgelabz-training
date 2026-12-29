// Program to calculate Euclidean distance and equation of a line given two points
import java.util.Scanner;

class LineGeometry {
    // Method to compute Euclidean distance using corrected formula sqrt((x2-x1)^2 + (y2-y1)^2)
    public double calculateEuclideanDistance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double squareExponent = 2.0;
        return Math.sqrt(Math.pow(dx, squareExponent) + Math.pow(dy, squareExponent));
    }

    // Method to compute {slope, yIntercept} for line y = m*x + b (returns null if vertical line)
    public double[] calculateLineEquation(double x1, double y1, double x2, double y2) {
        double zeroTolerance = 1e-12;
        if (Math.abs(x2 - x1) < zeroTolerance) {
            return null;
        }
        double slope = (y2 - y1) / (x2 - x1);
        double yIntercept = y1 - slope * x1;
        return new double[]{slope, yIntercept};
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);
        int coordinateCount = 4;
        String[] labels = {"x1", "y1", "x2", "y2"};
        double[] coords = new double[coordinateCount];

        // Take and validate coordinates for two points
        System.out.println("Enter coordinates for two points (x1, y1) and (x2, y2):");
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

        // Compute distance and line equation
        LineGeometry geometry = new LineGeometry();
        double distance = geometry.calculateEuclideanDistance(x1, y1, x2, y2);
        double[] lineParams = geometry.calculateLineEquation(x1, y1, x2, y2);

        // Display Euclidean distance and line equation
        System.out.printf("Euclidean Distance: %.4f%n", distance);
        if (lineParams == null) {
            System.out.printf("Equation of line: x = %.4f (vertical line; slope is undefined)%n", x1);
        } else {
            double slope = lineParams[0];
            double yIntercept = lineParams[1];
            System.out.printf("Slope (m): %.4f%n", slope);
            System.out.printf("Y-intercept (b): %.4f%n", yIntercept);
            if (yIntercept >= 0.0) {
                System.out.printf("Equation of line: y = %.4f * x + %.4f%n", slope, yIntercept);
            } else {
                System.out.printf("Equation of line: y = %.4f * x - %.4f%n", slope, Math.abs(yIntercept));
            }
        }

        // Close the Scanner Object
        input.close();
    }
}
