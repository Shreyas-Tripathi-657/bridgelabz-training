// Program to store digits of a number in an array, reverse them into another array, and display the result
import java.util.Scanner;

class ReverseNumber {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables
        int digitBase = 10;
        long zeroValue = 0L;

        // Take user input for a non-negative integer
        System.out.print("Enter a non-negative integer to reverse: ");

        // Validate that the entered value is an integer
        if (!input.hasNextLong()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }

        long number = input.nextLong();

        // Validate that the number is non-negative
        if (number < zeroValue) {
            System.err.println("Invalid Number. Please enter a non-negative integer.");
            input.close();
            System.exit(0);
        }

        // Find the count of digits in the number
        int digitCount = 0;
        long tempNumber = number;
        if (tempNumber == zeroValue) {
            digitCount = 1;
        } else {
            while (tempNumber > zeroValue) {
                digitCount++;
                tempNumber /= digitBase;
            }
        }

        // Store the digits in their original order inside the digits array
        int[] digits = new int[digitCount];
        tempNumber = number;
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = (int) (tempNumber % digitBase);
            tempNumber /= digitBase;
        }

        // Create another array to store the elements of digits array in reverse order
        int[] reversedDigits = new int[digits.length];
        for (int i = 0; i < reversedDigits.length; i++) {
            reversedDigits[i] = digits[digits.length - 1 - i];
        }

        // Display the reversed digits array
        System.out.print("\nReversed Number: ");
        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }
        System.out.println();

        // Display each element of the reversed array separately
        System.out.print("Reversed Array Elements: ");
        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i] + " ");
        }
        System.out.println();

        // Close the Scanner Object
        input.close();
    }
}
