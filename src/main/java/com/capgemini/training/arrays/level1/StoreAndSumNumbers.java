// Program to store up to 10 positive numbers in an array and compute their sum
import java.util.Scanner;

class StoreAndSumNumbers {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables, array, total, and index counter
        int maxElements = 10;
        double stopThreshold = 0.0;
        double[] numbers = new double[maxElements];
        double total = 0.0;
        int index = 0;

        // Take user inputs until 0/negative is entered or array limit is reached
        System.out.println("Enter up to " + maxElements + " positive numbers (enter 0 or negative number to stop):");
        while (true) {
            // Stop when the array reaches its maximum capacity
            if (index == numbers.length) {
                System.out.println("Maximum limit of " + maxElements + " numbers reached.");
                break;
            }

            System.out.print("Enter number " + (index + 1) + ": ");

            // Validate that the entered value is a numeric value
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Please enter a valid number.");
                input.next();
                continue;
            }

            double userNumber = input.nextDouble();

            // Break out of the loop if the user enters 0 or a negative number
            if (userNumber <= stopThreshold) {
                break;
            }

            // Store the valid positive number and increment index
            numbers[index] = userNumber;
            index++;
        }

        // Display the stored numbers and calculate the total sum
        System.out.println("\nStored Numbers:");
        for (int i = 0; i < numbers.length && i < index; i++) {
            System.out.println("Element " + (i + 1) + ": " + numbers[i]);
            total += numbers[i];
        }

        // Handle case when no positive numbers were entered
        if (index == 0) {
            System.out.println("No positive numbers were entered.");
        }

        // Display the sum of all stored numbers
        System.out.println("Total Sum: " + total);

        // Close the Scanner Object
        input.close();
    }
}
