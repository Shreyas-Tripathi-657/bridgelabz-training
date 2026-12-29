// NumberChecker utility program (Q2): digit count, digits array, duck, Armstrong, largest/smallest two digits
import java.util.Scanner;

class NumberCheckerBasic {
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

    // Static method to store digits of a number in an array (most significant first)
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

    // Static method to check duck number (standard definition: contains at least one zero digit after leading digit)
    // Note: The PDF wording states "non-zero digit"; standard duck numbers contain a zero digit (e.g., 102, 3210).
    public static boolean isDuckNumber(int[] digits) {
        int zeroDigit = 0;
        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == zeroDigit) {
                return true;
            }
        }
        return false;
    }

    // Static method to check Armstrong number using digits array
    public static boolean isArmstrongNumber(int number, int[] digits) {
        int power = digits.length;
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += (int) Math.round(Math.pow(digits[i], power));
        }
        return sum == number;
    }

    // Static method to find largest and second largest distinct digits initialized with Integer.MIN_VALUE
    public static int[] findLargestAndSecondLargest(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < digits.length; i++) {
            int current = digits[i];
            if (current > largest) {
                secondLargest = largest;
                largest = current;
            } else if (current > secondLargest && current != largest) {
                secondLargest = current;
            }
        }
        return new int[]{largest, secondLargest};
    }

    // Static method to find smallest and second smallest distinct digits initialized with Integer.MAX_VALUE
    public static int[] findSmallestAndSecondSmallest(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < digits.length; i++) {
            int current = digits[i];
            if (current < smallest) {
                secondSmallest = smallest;
                smallest = current;
            } else if (current < secondSmallest && current != smallest) {
                secondSmallest = current;
            }
        }
        return new int[]{smallest, secondSmallest};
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

        // Compute digit count and digits array
        int digitCount = countDigits(number);
        int[] digits = getDigits(number);

        // Display digit count and digits
        System.out.println("Digit count: " + digitCount);
        System.out.print("Digits: ");
        for (int i = 0; i < digits.length; i++) {
            System.out.print(digits[i] + " ");
        }
        System.out.println();

        // Display duck and Armstrong results
        System.out.println("Is Duck Number: " + isDuckNumber(digits));
        System.out.println("Is Armstrong Number: " + isArmstrongNumber(number, digits));

        // Display largest and second largest digits
        int[] largestTwo = findLargestAndSecondLargest(digits);
        System.out.println("Largest digit: " + largestTwo[0]);
        if (largestTwo[1] == Integer.MIN_VALUE) {
            System.out.println("Second largest digit: None (no distinct second largest digit)");
        } else {
            System.out.println("Second largest digit: " + largestTwo[1]);
        }

        // Display smallest and second smallest digits
        int[] smallestTwo = findSmallestAndSecondSmallest(digits);
        System.out.println("Smallest digit: " + smallestTwo[0]);
        if (smallestTwo[1] == Integer.MAX_VALUE) {
            System.out.println("Second smallest digit: None (no distinct second smallest digit)");
        } else {
            System.out.println("Second smallest digit: " + smallestTwo[1]);
        }

        // Close the Scanner Object
        input.close();
    }
}
