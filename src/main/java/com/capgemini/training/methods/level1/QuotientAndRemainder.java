// Program to find the remainder and quotient of two integers using a method
import java.util.Scanner;

class QuotientAndRemainder {
    // Static method to find and return {remainder, quotient}
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int remainder = number % divisor;
        int quotient = number / divisor;
        int[] results = {remainder, quotient};
        return results;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variable
        int zeroDivisor = 0;

        // Take and validate dividend input
        System.out.print("Enter the dividend (integer): ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int number = input.nextInt();

        // Take and validate divisor input
        System.out.print("Enter the divisor (non-zero integer): ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int divisor = input.nextInt();
        if (divisor == zeroDivisor) {
            System.err.println("Invalid Divisor. Division by zero is not allowed.");
            input.close();
            System.exit(0);
        }

        // Call method to compute remainder and quotient
        int[] results = findRemainderAndQuotient(number, divisor);
        int remainderIndex = 0;
        int quotientIndex = 1;

        // Display the results
        System.out.println("Quotient: " + results[quotientIndex]);
        System.out.println("Remainder: " + results[remainderIndex]);

        // Close the Scanner Object
        input.close();
    }
}
