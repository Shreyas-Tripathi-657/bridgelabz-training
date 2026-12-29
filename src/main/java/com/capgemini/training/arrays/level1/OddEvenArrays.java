// Program to separate odd and even numbers from 1 to a natural number into two arrays
import java.util.Scanner;

class OddEvenArrays {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables
        int minNaturalNumber = 1;
        int evenDivisor = 2;
        int remainderZero = 0;

        // Take user input for a natural number
        System.out.print("Enter a natural number: ");

        // Validate that the entered value is an integer
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid natural number.");
            input.close();
            System.exit(0);
        }

        int number = input.nextInt();

        // Validate that the number is a natural number (greater than or equal to 1)
        if (number < minNaturalNumber) {
            System.err.println("Invalid Number. Please enter a natural number (>= 1).");
            input.close();
            System.exit(0);
        }

        // Create arrays to hold even and odd numbers and initialize index counters
        int arraySize = number / evenDivisor + 1;
        int[] evenNumbers = new int[arraySize];
        int[] oddNumbers = new int[arraySize];
        int evenIndex = 0;
        int oddIndex = 0;

        // Separate odd and even numbers between 1 and the entered number
        for (int i = minNaturalNumber; i <= number; i++) {
            if (i % evenDivisor == remainderZero) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // Display the odd numbers array
        System.out.print("\nOdd numbers: ");
        for (int i = 0; i < oddNumbers.length && i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        // Display the even numbers array
        System.out.print("\nEven numbers: ");
        for (int i = 0; i < evenNumbers.length && i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();

        // Close the Scanner Object
        input.close();
    }
}
