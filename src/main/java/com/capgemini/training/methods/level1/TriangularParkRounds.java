// Program to compute the number of rounds an athlete must run in a triangular park for 5 km
import java.util.Scanner;

class TriangularParkRounds {
    // Method to compute the perimeter of the triangular park
    public double calculatePerimeter(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        return perimeter;
    }

    // Method to compute the number of rounds required to complete the target distance
    public double calculateRounds(double side1, double side2, double side3, double targetDistanceMeters) {
        double perimeter = calculatePerimeter(side1, side2, side3);
        double rounds = targetDistanceMeters / perimeter;
        return rounds;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables for target distance and validation
        double targetDistanceKm = 5.0;
        double metersPerKm = 1000.0;
        double targetDistanceMeters = targetDistanceKm * metersPerKm;
        double minSideLength = 0.0;

        // Take and validate input for side 1
        System.out.print("Enter side 1 of the triangular park (in meters): ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a valid number.");
            input.close();
            System.exit(0);
        }
        double side1 = input.nextDouble();

        // Take and validate input for side 2
        System.out.print("Enter side 2 of the triangular park (in meters): ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a valid number.");
            input.close();
            System.exit(0);
        }
        double side2 = input.nextDouble();

        // Take and validate input for side 3
        System.out.print("Enter side 3 of the triangular park (in meters): ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a valid number.");
            input.close();
            System.exit(0);
        }
        double side3 = input.nextDouble();

        // Validate positive lengths and the triangle inequality condition
        if (side1 <= minSideLength || side2 <= minSideLength || side3 <= minSideLength) {
            System.err.println("Invalid Side Lengths. All sides must be greater than 0.");
            input.close();
            System.exit(0);
        }
        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            System.err.println("Invalid Triangle. The sum of any two sides must be greater than the third side.");
            input.close();
            System.exit(0);
        }

        // Create object and compute perimeter and required rounds
        TriangularParkRounds runner = new TriangularParkRounds();
        double perimeter = runner.calculatePerimeter(side1, side2, side3);
        double rounds = runner.calculateRounds(side1, side2, side3, targetDistanceMeters);

        // Display the results
        System.out.printf("Perimeter of the park: %.2f meters%n", perimeter);
        System.out.printf("Rounds required to complete a %.1f km run: %.2f rounds%n", targetDistanceKm, rounds);
        System.out.println("Whole rounds needed to finish at least 5 km: " + (int) Math.ceil(rounds));

        // Close the Scanner Object
        input.close();
    }
}
