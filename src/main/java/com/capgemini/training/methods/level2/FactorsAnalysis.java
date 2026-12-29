// Program to find factors of a number and compute their sum, product, and sum of squares
import java.util.Scanner;

class FactorsAnalysis {
    // Static method to find all factors using two loops (count then store)
    public static int[] findFactors(int number) {
        int startFactor = 1;
        int remainderZero = 0;
        int factorCount = 0;

        // First loop: count the number of factors
        for (int i = startFactor; i <= number; i++) {
            if (number % i == remainderZero) {
                factorCount++;
            }
        }

        // Initialize array with exact count
        int[] factors = new int[factorCount];
        int index = 0;

        // Second loop: store each factor in the array
        for (int i = startFactor; i <= number; i++) {
            if (number % i == remainderZero) {
                factors[index] = i;
                index++;
            }
        }
        return factors;
    }

    // Method to find the sum of factors
    public static int findSumOfFactors(int[] factors) {
        int sum = 0;
        for (int i = 0; i < factors.length; i++) {
            sum += factors[i];
        }
        return sum;
    }

    // Method to find the product of factors
    public static double findProductOfFactors(int[] factors) {
        double product = 1.0;
        for (int i = 0; i < factors.length; i++) {
            product *= factors[i];
        }
        return product;
    }

    // Method to find the sum of squares of factors using Math.pow()
    public static double findSumOfSquaresOfFactors(int[] factors) {
        double squareExponent = 2.0;
        double sumOfSquares = 0.0;
        for (int i = 0; i < factors.length; i++) {
            sumOfSquares += Math.pow(factors[i], squareExponent);
        }
        return sumOfSquares;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variable
        int minPositiveNumber = 1;

        // Take and validate positive integer input
        System.out.print("Enter a positive integer: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int number = input.nextInt();
        if (number < minPositiveNumber) {
            System.err.println("Invalid Number. Please enter a positive integer (>= 1).");
            input.close();
            System.exit(0);
        }

        // Compute factors and statistics
        int[] factors = findFactors(number);
        int sum = findSumOfFactors(factors);
        double product = findProductOfFactors(factors);
        double sumOfSquares = findSumOfSquaresOfFactors(factors);

        // Display all factors and calculated results
        System.out.print("Factors of " + number + ": ");
        for (int i = 0; i < factors.length; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println("\nSum of factors: " + sum);
        System.out.printf("Product of factors: %.0f%n", product);
        System.out.printf("Sum of squares of factors: %.0f%n", sumOfSquares);

        // Close the Scanner Object
        input.close();
    }
}
