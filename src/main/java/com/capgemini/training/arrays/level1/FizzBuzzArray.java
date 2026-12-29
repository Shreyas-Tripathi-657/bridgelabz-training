// Program to store FizzBuzz results from 0 to a positive integer in a String array and display them
import java.util.Scanner;

class FizzBuzzArray {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables for FizzBuzz rules
        int minPositiveNumber = 1;
        int zeroValue = 0;
        int fizzDivisor = 3;
        int buzzDivisor = 5;

        // Take user input for a positive integer
        System.out.print("Enter a positive integer: ");

        // Validate that the entered value is an integer
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }

        int number = input.nextInt();

        // Validate that the number is positive
        if (number < minPositiveNumber) {
            System.err.println("Invalid Number. Please enter a positive integer (>= 1).");
            input.close();
            System.exit(0);
        }

        // Create a String array to store results from 0 to number inclusive
        String[] results = new String[number + 1];

        // Populate the array with Fizz, Buzz, FizzBuzz, or the number itself
        for (int i = 0; i < results.length; i++) {
            if (i == zeroValue) {
                results[i] = String.valueOf(i);
            } else if (i % fizzDivisor == zeroValue && i % buzzDivisor == zeroValue) {
                results[i] = "FizzBuzz";
            } else if (i % fizzDivisor == zeroValue) {
                results[i] = "Fizz";
            } else if (i % buzzDivisor == zeroValue) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Display each index position and its corresponding FizzBuzz result
        System.out.println("\nFizzBuzz Results:");
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
