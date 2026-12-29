// Program to find the frequency of each digit in a number using arrays
import java.util.Scanner;

class DigitFrequency {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables
        int digitBase = 10;
        long zeroValue = 0L;

        // Take user input for a non-negative integer
        System.out.print("Enter a non-negative integer: ");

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

        // Save all digits of the number in an array
        int[] digits = new int[digitCount];
        tempNumber = number;
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = (int) (tempNumber % digitBase);
            tempNumber /= digitBase;
        }

        // Calculate the frequency of each digit using a frequency array of size 10
        int[] frequency = new int[digitBase];
        for (int i = 0; i < digits.length; i++) {
            int currentDigit = digits[i];
            frequency[currentDigit]++;
        }

        // Display the frequency of each digit present in the number
        System.out.println("\nDigit Frequencies for " + number + ":");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " -> " + frequency[i] + " time(s)");
            }
        }

        // Close the Scanner Object
        input.close();
    }
}
