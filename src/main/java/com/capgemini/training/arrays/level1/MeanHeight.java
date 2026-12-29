// Program to calculate the mean height of 11 players in a football team
import java.util.Scanner;

class MeanHeight {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables and array for storing player heights
        int teamSize = 11;
        double minValidHeight = 0.0;
        double[] heights = new double[teamSize];
        double sum = 0.0;

        // Take user input for the heights of all 11 players
        System.out.println("Enter the heights of " + teamSize + " football players (in cm or m):");
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Player " + (i + 1) + " height: ");

            // Validate that the entered value is a valid number
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Please enter a valid numeric height.");
                input.next();
                i--;
                continue;
            }

            double currentHeight = input.nextDouble();

            // Validate that the height is positive
            if (currentHeight <= minValidHeight) {
                System.err.println("Invalid height. Height must be a positive number.");
                i--;
                continue;
            }

            heights[i] = currentHeight;
        }

        // Calculate the sum of all heights
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // Calculate and display the mean height
        double meanHeight = sum / heights.length;
        System.out.printf("%nMean height of the football team: %.2f%n", meanHeight);

        // Close the Scanner Object
        input.close();
    }
}
