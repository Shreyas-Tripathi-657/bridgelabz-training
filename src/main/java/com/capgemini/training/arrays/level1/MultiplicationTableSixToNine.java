// Program to find and display the multiplication table of a number from 6 to 9 using an array
import java.util.Scanner;

class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables for the multiplier range and result array
        int startMultiplier = 6;
        int endMultiplier = 9;
        int tableSize = endMultiplier - startMultiplier + 1;
        int[] multiplicationResult = new int[tableSize];

        // Take user input for the number
        System.out.print("Enter an integer: ");

        // Validate that the entered value is an integer
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }

        int number = input.nextInt();

        // Calculate and store multiplication results from 6 to 9
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            multiplicationResult[i] = number * multiplier;
        }

        // Display the multiplication table from the array
        System.out.println("\nMultiplication Table of " + number + " from " + startMultiplier + " to " + endMultiplier + ":");
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
