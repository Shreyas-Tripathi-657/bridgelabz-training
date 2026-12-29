// NumberChecker utility program (Q5): prime, neon, spy, automorphic, and buzz numbers
import java.util.Scanner;

class NumberCheckerSpecial {
    // Static method to check if a number is prime
    public static boolean isPrime(int number) {
        int minPrime = 2;
        int remainderZero = 0;
        if (number < minPrime) {
            return false;
        }
        for (int i = minPrime; i <= number / i; i++) {
            if (number % i == remainderZero) {
                return false;
            }
        }
        return true;
    }

    // Static method to check if a number is a neon number (sum of digits of square equals number)
    public static boolean isNeonNumber(int number) {
        int digitBase = 10;
        long square = (long) number * number;
        long digitSum = 0L;

        while (square > 0L) {
            digitSum += square % digitBase;
            square /= digitBase;
        }
        return digitSum == number;
    }

    // Static method to check if a number is a spy number (sum of digits equals product of digits)
    public static boolean isSpyNumber(int number) {
        int digitBase = 10;
        int zeroValue = 0;
        if (number == zeroValue) {
            return true;
        }

        int sum = 0;
        long product = 1L;
        int temp = number;
        while (temp > zeroValue) {
            int digit = temp % digitBase;
            sum += digit;
            product *= digit;
            temp /= digitBase;
        }
        return sum == product;
    }

    // Static method to check if a number is automorphic (square ends with the number itself)
    public static boolean isAutomorphicNumber(int number) {
        int digitBase = 10;
        long square = (long) number * number;
        long tempNumber = number;

        if (tempNumber == 0L) {
            return true;
        }
        while (tempNumber > 0L) {
            if (square % digitBase != tempNumber % digitBase) {
                return false;
            }
            square /= digitBase;
            tempNumber /= digitBase;
        }
        return true;
    }

    // Static method to check if a number is a buzz number (divisible by 7 or ends with 7)
    public static boolean isBuzzNumber(int number) {
        int buzzDigit = 7;
        int digitBase = 10;
        int remainderZero = 0;
        return (number % buzzDigit == remainderZero) || (number % digitBase == buzzDigit);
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

        // Display all special number checks
        System.out.println("Results for " + number + ":");
        System.out.println("Is Prime Number: " + isPrime(number));
        System.out.println("Is Neon Number: " + isNeonNumber(number));
        System.out.println("Is Spy Number: " + isSpyNumber(number));
        System.out.println("Is Automorphic Number: " + isAutomorphicNumber(number));
        System.out.println("Is Buzz Number: " + isBuzzNumber(number));

        // Close the Scanner Object
        input.close();
    }
}
