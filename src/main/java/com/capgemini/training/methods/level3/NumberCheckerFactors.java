// NumberChecker utility program (Q6): factors, stats, perfect, abundant, deficient, and strong numbers
import java.util.Scanner;

class NumberCheckerFactors {
    // Static method to find all factors using two loops (count then populate)
    public static int[] findFactors(int number) {
        int startFactor = 1;
        int remainderZero = 0;
        int count = 0;

        // First loop: count factors
        for (int i = startFactor; i <= number; i++) {
            if (number % i == remainderZero) {
                count++;
            }
        }

        // Second loop: store factors
        int[] factors = new int[count];
        int index = 0;
        for (int i = startFactor; i <= number; i++) {
            if (number % i == remainderZero) {
                factors[index] = i;
                index++;
            }
        }
        return factors;
    }

    // Static method to find the greatest factor from the factors array
    public static int findGreatestFactor(int[] factors) {
        int greatest = factors[0];
        for (int i = 1; i < factors.length; i++) {
            if (factors[i] > greatest) {
                greatest = factors[i];
            }
        }
        return greatest;
    }

    // Static method to calculate the sum of all factors
    public static int findSumOfFactors(int[] factors) {
        int sum = 0;
        for (int i = 0; i < factors.length; i++) {
            sum += factors[i];
        }
        return sum;
    }

    // Static method to calculate the product of all factors
    public static double findProductOfFactors(int[] factors) {
        double product = 1.0;
        for (int i = 0; i < factors.length; i++) {
            product *= factors[i];
        }
        return product;
    }

    // Static method to calculate product of cube of all factors using Math.pow()
    public static double findProductOfCubeOfFactors(int[] factors) {
        double cubeExponent = 3.0;
        double product = 1.0;
        for (int i = 0; i < factors.length; i++) {
            product *= Math.pow(factors[i], cubeExponent);
        }
        return product;
    }

    // Helper method to compute sum of proper divisors (excluding the number itself)
    public static int findSumOfProperDivisors(int number, int[] factors) {
        int sum = 0;
        for (int i = 0; i < factors.length; i++) {
            if (factors[i] != number) {
                sum += factors[i];
            }
        }
        return sum;
    }

    // Static method to check if a number is perfect (sum of proper divisors == number)
    public static boolean isPerfectNumber(int number, int[] factors) {
        return findSumOfProperDivisors(number, factors) == number;
    }

    // Static method to check if a number is abundant (sum of proper divisors > number)
    public static boolean isAbundantNumber(int number, int[] factors) {
        return findSumOfProperDivisors(number, factors) > number;
    }

    // Static method to check if a number is deficient (sum of proper divisors < number)
    public static boolean isDeficientNumber(int number, int[] factors) {
        return findSumOfProperDivisors(number, factors) < number;
    }

    // Helper method to compute factorial of a single digit (0-9)
    public static int findFactorial(int digit) {
        int factorial = 1;
        for (int i = 2; i <= digit; i++) {
            factorial *= i;
        }
        return factorial;
    }

    // Static method to check if a number is a strong number (sum of factorials of digits == number)
    public static boolean isStrongNumber(int number) {
        int digitBase = 10;
        int temp = number;
        int factorialSum = 0;

        while (temp > 0) {
            int digit = temp % digitBase;
            factorialSum += findFactorial(digit);
            temp /= digitBase;
        }
        return factorialSum == number;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);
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

        // Compute factors and display factor statistics
        int[] factors = findFactors(number);
        System.out.print("Factors of " + number + ": ");
        for (int i = 0; i < factors.length; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println("\nGreatest factor: " + findGreatestFactor(factors));
        System.out.println("Sum of factors: " + findSumOfFactors(factors));
        System.out.printf("Product of factors: %.0f%n", findProductOfFactors(factors));
        System.out.printf("Product of cubes of factors: %.0f%n", findProductOfCubeOfFactors(factors));

        // Display number classification results
        System.out.println("Is Perfect Number: " + isPerfectNumber(number, factors));
        System.out.println("Is Abundant Number: " + isAbundantNumber(number, factors));
        System.out.println("Is Deficient Number: " + isDeficientNumber(number, factors));
        System.out.println("Is Strong Number: " + isStrongNumber(number));

        // Close the Scanner Object
        input.close();
    }
}
