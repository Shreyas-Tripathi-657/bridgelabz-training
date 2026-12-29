// Program to compute the sum of n natural numbers recursively and compare with n*(n+1)/2
import java.util.Scanner;

class NaturalNumberSumComparison {
    // Recursive method to compute the sum of first n natural numbers
    public long findSumRecursive(int number) {
        int baseCaseValue = 1;
        if (number == baseCaseValue) {
            return baseCaseValue;
        }
        return number + findSumRecursive(number - 1);
    }

    // Formula method to compute the sum of first n natural numbers
    public long findSumFormula(int number) {
        long divisor = 2L;
        long sum = ((long) number * (number + 1)) / divisor;
        return sum;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variables (cap protects recursion stack depth)
        int minNaturalNumber = 1;
        int maxSafeRecursionDepth = 5000;

        // Take and validate natural number input
        System.out.print("Enter a natural number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int number = input.nextInt();
        if (number < minNaturalNumber) {
            System.err.println("Invalid Number. Not a natural number (must be >= 1).");
            input.close();
            System.exit(0);
        }
        if (number > maxSafeRecursionDepth) {
            System.err.println("Input too large for safe recursion. Please enter a number <= " + maxSafeRecursionDepth + ".");
            input.close();
            System.exit(0);
        }

        // Compute both sums
        NaturalNumberSumComparison calculator = new NaturalNumberSumComparison();
        long recursiveSum = calculator.findSumRecursive(number);
        long formulaSum = calculator.findSumFormula(number);

        // Display and compare the two results
        System.out.println("Sum using recursion: " + recursiveSum);
        System.out.println("Sum using formula n*(n+1)/2: " + formulaSum);
        if (recursiveSum == formulaSum) {
            System.out.println("Both computations match and are correct.");
        } else {
            System.out.println("The two computations do not match.");
        }

        // Close the Scanner Object
        input.close();
    }
}
