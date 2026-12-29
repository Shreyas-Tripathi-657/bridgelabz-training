// Program to generate and display the multiplication table of a number from 1 to 10 using an array
import java.util.Scanner;

class MultiplicationTable {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables and array for storing multiplication results
        int tableSize = 10;
        int startMultiplier = 1;
        int[] multiplicationTable = new int[tableSize];

        // Take user input for the number
        System.out.print("Enter an integer to print its multiplication table: ");

        // Validate that the entered value is an integer
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }

        int number = input.nextInt();

        // Compute and store multiplication results from 1 to 10
        for (int i = 0; i < multiplicationTable.length; i++) {
            int multiplier = startMultiplier + i;
            multiplicationTable[i] = number * multiplier;
        }

        // Display the multiplication table from the array
        System.out.println("\nMultiplication Table of " + number + ":");
        for (int i = 0; i < multiplicationTable.length; i++) {
            int multiplier = startMultiplier + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationTable[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
