// Program to find the sum of first n natural numbers using a loop inside a method
import java.util.Scanner;

class SumOfNaturalNumbers {
    // Method to compute sum of natural numbers from 1 to n using a loop
    public long calculateSumUsingLoop(int number) {
        long sum = 0L;
        int startNumber = 1;
        for (int i = startNumber; i <= number; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variable
        int minNaturalNumber = 1;

        // Take and validate natural number input
        System.out.print("Enter a natural number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int number = input.nextInt();
        if (number < minNaturalNumber) {
            System.err.println("Invalid Number. Please enter a natural number (>= 1).");
            input.close();
            System.exit(0);
        }

        // Calculate and display the sum using the loop method
        SumOfNaturalNumbers calculator = new SumOfNaturalNumbers();
        long totalSum = calculator.calculateSumUsingLoop(number);
        System.out.println("The sum of the first " + number + " natural numbers is: " + totalSum);

        // Close the Scanner Object
        input.close();
    }
}
