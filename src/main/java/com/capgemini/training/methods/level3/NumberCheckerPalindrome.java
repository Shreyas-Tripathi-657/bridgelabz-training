// NumberChecker utility program (Q4): reverse digits array, array equality, palindrome, and duck number
import java.util.Scanner;

class NumberCheckerPalindrome {
    // Static method to count digits in a non-negative integer
    public static int countDigits(int number) {
        int digitBase = 10;
        int zeroValue = 0;
        if (number == zeroValue) {
            return 1;
        }

        int count = 0;
        int temp = number;
        while (temp > zeroValue) {
            count++;
            temp /= digitBase;
        }
        return count;
    }

    // Static method to store digits of a number in an array
    public static int[] getDigits(int number) {
        int digitBase = 10;
        int count = countDigits(number);
        int[] digits = new int[count];
        int temp = number;

        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = temp % digitBase;
            temp /= digitBase;
        }
        return digits;
    }

    // Static method to reverse an integer array into a new array
    public static int[] reverseArray(int[] digits) {
        int[] reversed = new int[digits.length];
        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }
        return reversed;
    }

    // Static method to compare two integer arrays for element-by-element equality
    public static boolean areArraysEqual(int[] firstArray, int[] secondArray) {
        if (firstArray.length != secondArray.length) {
            return false;
        }
        for (int i = 0; i < firstArray.length; i++) {
            if (firstArray[i] != secondArray[i]) {
                return false;
            }
        }
        return true;
    }

    // Static method to check if a number is a palindrome using digit arrays
    public static boolean isPalindrome(int number) {
        int[] digits = getDigits(number);
        int[] reversed = reverseArray(digits);
        return areArraysEqual(digits, reversed);
    }

    // Static method to check duck number (standard definition: contains at least one zero digit after leading digit)
    // Note: The PDF wording states "non-zero digit"; standard duck numbers contain a zero digit (e.g., 102, 3210).
    public static boolean isDuckNumber(int[] digits) {
        int zeroDigit = 0;
        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == zeroDigit) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);
        int zeroValue = 0;

        // Take and validate non-negative integer input
        System.out.print("Enter a non-negative integer: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int number = input.nextInt();
        if (number < zeroValue) {
            System.err.println("Invalid Number. Please enter a non-negative integer.");
            input.close();
            System.exit(0);
        }

        // Compute digit arrays and checks
        int[] digits = getDigits(number);
        int[] reversedDigits = reverseArray(digits);
        boolean arraysEqual = areArraysEqual(digits, reversedDigits);
        boolean palindrome = isPalindrome(number);
        boolean duck = isDuckNumber(digits);

        // Display original and reversed arrays
        System.out.print("Original digits: ");
        for (int i = 0; i < digits.length; i++) {
            System.out.print(digits[i] + " ");
        }
        System.out.print("\nReversed digits: ");
        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i] + " ");
        }
        System.out.println("\nOriginal and Reversed Arrays Equal: " + arraysEqual);
        System.out.println("Is Palindrome Number: " + palindrome);
        System.out.println("Is Duck Number: " + duck);

        // Close the Scanner Object
        input.close();
    }
}
