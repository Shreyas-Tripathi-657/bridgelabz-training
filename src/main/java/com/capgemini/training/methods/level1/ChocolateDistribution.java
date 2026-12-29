// Program to divide N chocolates equally among M children using a method
import java.util.Scanner;

class ChocolateDistribution {
    // Static method to find and return {remainingChocolates, chocolatesPerChild}
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int remainder = number % divisor;
        int quotient = number / divisor;
        int[] results = {remainder, quotient};
        return results;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variables
        int minChocolates = 0;
        int minChildren = 1;

        // Take and validate input for number of chocolates
        System.out.print("Enter the number of chocolates: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int numberOfChocolates = input.nextInt();
        if (numberOfChocolates < minChocolates) {
            System.err.println("Invalid Input. Number of chocolates cannot be negative.");
            input.close();
            System.exit(0);
        }

        // Take and validate input for number of children
        System.out.print("Enter the number of children: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int numberOfChildren = input.nextInt();
        if (numberOfChildren < minChildren) {
            System.err.println("Invalid Input. Number of children must be at least 1.");
            input.close();
            System.exit(0);
        }

        // Call method to distribute chocolates
        int[] distribution = findRemainderAndQuotient(numberOfChocolates, numberOfChildren);
        int remainingIndex = 0;
        int perChildIndex = 1;

        // Display the results
        System.out.println("Chocolates each child gets: " + distribution[perChildIndex]);
        System.out.println("Remaining chocolates: " + distribution[remainingIndex]);

        // Close the Scanner Object
        input.close();
    }
}
