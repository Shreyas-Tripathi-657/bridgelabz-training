// Program to analyze 5 integers for sign, parity, and compare first and last elements using methods
import java.util.Scanner;

class NumberArrayAnalysis {
    // Method to check whether a number is positive
    public boolean isPositive(int number) {
        int zeroValue = 0;
        return number > zeroValue;
    }

    // Method to check whether a number is even
    public boolean isEven(int number) {
        int evenDivisor = 2;
        int remainderZero = 0;
        return number % evenDivisor == remainderZero;
    }

    // Method to compare two numbers: returns 1 if >, 0 if ==, -1 if <
    public int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        } else if (number1 == number2) {
            return 0;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare array for 5 integers
        int totalNumbers = 5;
        int zeroValue = 0;
        int[] numbers = new int[totalNumbers];

        // Take and validate 5 integers
        System.out.println("Enter " + totalNumbers + " integers:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Please enter a valid integer.");
                input.next();
                i--;
                continue;
            }
            numbers[i] = input.nextInt();
        }

        // Create analyzer object and evaluate each element using array length
        NumberArrayAnalysis analyzer = new NumberArrayAnalysis();
        System.out.println("\nNumber Analysis:");
        for (int i = 0; i < numbers.length; i++) {
            int currentNumber = numbers[i];
            if (currentNumber == zeroValue) {
                System.out.println(currentNumber + " is zero.");
            } else if (analyzer.isPositive(currentNumber)) {
                if (analyzer.isEven(currentNumber)) {
                    System.out.println(currentNumber + " is positive and even.");
                } else {
                    System.out.println(currentNumber + " is positive and odd.");
                }
            } else {
                System.out.println(currentNumber + " is negative.");
            }
        }

        // Compare first and last elements using compare() method
        int firstElement = numbers[0];
        int lastElement = numbers[numbers.length - 1];
        int comparison = analyzer.compare(firstElement, lastElement);

        System.out.println("\nComparison of First and Last Elements:");
        if (comparison == 1) {
            System.out.println("First element (" + firstElement + ") is greater than last element (" + lastElement + ").");
        } else if (comparison == 0) {
            System.out.println("First element (" + firstElement + ") is equal to last element (" + lastElement + ").");
        } else {
            System.out.println("First element (" + firstElement + ") is less than last element (" + lastElement + ").");
        }

        // Close the Scanner Object
        input.close();
    }
}
