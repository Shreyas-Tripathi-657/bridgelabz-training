// NumberChecker utility program (Q3): digit sum, sum of squares, Harshad number, and 2D digit frequency
import java.util.Scanner;

class NumberCheckerHarshad {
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

    // Static method to find sum of digits using digits array
    public static int findSumOfDigits(int[] digits) {
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];
        }
        return sum;
    }

    // Static method to find sum of squares of digits using Math.pow()
    public static double findSumOfSquaresOfDigits(int[] digits) {
        double squareExponent = 2.0;
        double sumOfSquares = 0.0;
        for (int i = 0; i < digits.length; i++) {
            sumOfSquares += Math.pow(digits[i], squareExponent);
        }
        return sumOfSquares;
    }

    // Static method to check Harshad number (divisible by sum of its digits)
    public static boolean isHarshadNumber(int number, int[] digits) {
        int digitSum = findSumOfDigits(digits);
        int zeroValue = 0;
        if (digitSum == zeroValue) {
            return false;
        }
        return number % digitSum == zeroValue;
    }

    // Static method to store digit frequency in a 2D array [digit][frequency]
    public static int[][] findDigitFrequency(int[] digits) {
        int totalDigits = 10;
        int columns = 2;
        int digitColumn = 0;
        int freqColumn = 1;
        int[][] frequencyTable = new int[totalDigits][columns];

        // Initialize digit labels in column 0
        for (int i = 0; i < frequencyTable.length; i++) {
            frequencyTable[i][digitColumn] = i;
        }

        // Count occurrences in column 1
        for (int i = 0; i < digits.length; i++) {
            int currentDigit = digits[i];
            frequencyTable[currentDigit][freqColumn]++;
        }
        return frequencyTable;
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

        // Compute results using static methods
        int[] digits = getDigits(number);
        int digitSum = findSumOfDigits(digits);
        double sumOfSquares = findSumOfSquaresOfDigits(digits);
        boolean harshad = isHarshadNumber(number, digits);
        int[][] frequencyTable = findDigitFrequency(digits);

        // Display summary results
        System.out.println("Digit count: " + countDigits(number));
        System.out.println("Sum of digits: " + digitSum);
        System.out.printf("Sum of squares of digits: %.0f%n", sumOfSquares);
        System.out.println("Is Harshad Number: " + harshad);

        // Display 2D digit frequency table
        System.out.println("\nDigit Frequency Table (Digit -> Frequency):");
        for (int i = 0; i < frequencyTable.length; i++) {
            if (frequencyTable[i][1] > zeroValue) {
                System.out.println(frequencyTable[i][0] + " -> " + frequencyTable[i][1]);
            }
        }

        // Close the Scanner Object
        input.close();
    }
}
