// Program to store all digits of a number using a dynamically growing array and find largest and second-largest digits
import java.util.Scanner;

class LargestDigitsDynamic {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables
        int maxDigit = 10;
        int digitIncrement = 10;
        int digitBase = 10;
        long zeroValue = 0L;

        // Take user input for a number (long supports numbers with more than 10 digits)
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

        // Define initial array to store digits and initialize index counter
        int[] digits = new int[maxDigit];
        int index = 0;
        long tempNumber = number;

        // Handle the special case where the entered number is 0
        if (tempNumber == zeroValue) {
            digits[index] = 0;
            index++;
        } else {
            // Extract all digits, resizing the array by 10 whenever capacity is reached
            while (tempNumber != zeroValue) {
                // Resize array before adding if index equals current maxDigit
                if (index == maxDigit) {
                    maxDigit += digitIncrement;
                    int[] temp = new int[maxDigit];

                    // Copy existing digits into the larger temp array
                    for (int i = 0; i < digits.length; i++) {
                        temp[i] = digits[i];
                    }

                    // Reassign digits reference to the resized array
                    digits = temp;
                }

                digits[index] = (int) (tempNumber % digitBase);
                tempNumber /= digitBase;
                index++;
            }
        }

        // Initialize variables to store largest and second-largest digits
        int largest = 0;
        int secondLargest = 0;
        boolean hasSecondLargest = false;

        // Loop through all stored digits to find largest and second-largest distinct digits
        for (int i = 0; i < digits.length && i < index; i++) {
            int currentDigit = digits[i];

            if (currentDigit > largest) {
                if (i > 0) {
                    secondLargest = largest;
                    hasSecondLargest = true;
                }
                largest = currentDigit;
            } else if (currentDigit != largest) {
                if (!hasSecondLargest || currentDigit > secondLargest) {
                    secondLargest = currentDigit;
                    hasSecondLargest = true;
                }
            }
        }

        // Display the stored digits and results
        System.out.print("Stored digits (" + index + " total): ");
        for (int i = 0; i < digits.length && i < index; i++) {
            System.out.print(digits[i] + " ");
        }
        System.out.println("\nLargest digit: " + largest);
        if (hasSecondLargest) {
            System.out.println("Second largest digit: " + secondLargest);
        } else {
            System.out.println("Second largest digit: " + secondLargest + " (no distinct second largest digit)");
        }

        // Close the Scanner Object
        input.close();
    }
}
