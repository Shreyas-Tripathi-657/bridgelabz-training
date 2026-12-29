// Program to check 5 user-entered numbers for sign, parity, and compare first and last elements
import java.util.Scanner;

class NumberCheck {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables and array to store 5 integers
        int totalNumbers = 5;
        int zeroValue = 0;
        int evenDivisor = 2;
        int firstIndex = 0;
        int[] numbers = new int[totalNumbers];

        // Take user input for 5 integers
        System.out.println("Enter " + totalNumbers + " integers:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");

            // Validate that the entered value is an integer
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Please enter a valid integer.");
                input.next();
                i--;
                continue;
            }

            numbers[i] = input.nextInt();
        }

        // Check whether each number is positive (even/odd), negative, or zero
        System.out.println("\nNumber Analysis:");
        for (int i = 0; i < numbers.length; i++) {
            int currentNumber = numbers[i];

            if (currentNumber > zeroValue) {
                if (currentNumber % evenDivisor == zeroValue) {
                    System.out.println(currentNumber + " is positive and even.");
                } else {
                    System.out.println(currentNumber + " is positive and odd.");
                }
            } else if (currentNumber < zeroValue) {
                System.out.println(currentNumber + " is negative.");
            } else {
                System.out.println(currentNumber + " is zero.");
            }
        }

        // Compare the first and last elements of the array
        int lastIndex = numbers.length - 1;
        int firstElement = numbers[firstIndex];
        int lastElement = numbers[lastIndex];

        System.out.println("\nComparison of First and Last Elements:");
        if (firstElement == lastElement) {
            System.out.println("First element (" + firstElement + ") is equal to last element (" + lastElement + ").");
        } else if (firstElement > lastElement) {
            System.out.println("First element (" + firstElement + ") is greater than last element (" + lastElement + ").");
        } else {
            System.out.println("First element (" + firstElement + ") is less than last element (" + lastElement + ").");
        }

        // Close the Scanner Object
        input.close();
    }
}
