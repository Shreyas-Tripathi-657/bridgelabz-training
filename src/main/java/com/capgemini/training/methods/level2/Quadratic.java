// Program to find the real roots of quadratic equation ax^2 + bx + c = 0
import java.util.Scanner;

class Quadratic {
    // Method to compute real roots using corrected discriminant formula delta = b^2 - 4*a*c
    public double[] findRoots(double a, double b, double c) {
        double zeroValue = 0.0;
        double delta = Math.pow(b, 2) - (4.0 * a * c);
        double denominator = 2.0 * a;

        if (delta > zeroValue) {
            double sqrtDelta = Math.sqrt(delta);
            double root1 = (-b + sqrtDelta) / denominator;
            double root2 = (-b - sqrtDelta) / denominator;
            return new double[]{root1, root2};
        } else if (delta == zeroValue) {
            double singleRoot = -b / denominator;
            return new double[]{singleRoot};
        } else {
            return new double[0];
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variable
        double zeroValue = 0.0;

        // Take and validate coefficient a (must be non-zero for a quadratic equation)
        System.out.print("Enter coefficient a (non-zero): ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a numeric value.");
            input.close();
            System.exit(0);
        }
        double a = input.nextDouble();
        if (a == zeroValue) {
            System.err.println("Invalid Coefficient. Coefficient 'a' cannot be 0 for a quadratic equation.");
            input.close();
            System.exit(0);
        }

        // Take and validate coefficient b
        System.out.print("Enter coefficient b: ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a numeric value.");
            input.close();
            System.exit(0);
        }
        double b = input.nextDouble();

        // Take and validate coefficient c
        System.out.print("Enter coefficient c: ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a numeric value.");
            input.close();
            System.exit(0);
        }
        double c = input.nextDouble();

        // Find and display real roots
        Quadratic quadraticSolver = new Quadratic();
        double[] roots = quadraticSolver.findRoots(a, b, c);

        if (roots.length == 2) {
            System.out.printf("Two real roots: x1 = %.4f, x2 = %.4f%n", roots[0], roots[1]);
        } else if (roots.length == 1) {
            System.out.printf("One real root: x = %.4f%n", roots[0]);
        } else {
            System.out.println("No real roots exist (discriminant is negative).");
        }

        // Close the Scanner Object
        input.close();
    }
}
