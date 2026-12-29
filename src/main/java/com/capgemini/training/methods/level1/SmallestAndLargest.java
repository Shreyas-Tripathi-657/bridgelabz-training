// Program to find the smallest and largest of 3 integers using a single method
import java.util.Scanner;

class SmallestAndLargest {
    // Static method to find and return {smallest, largest} of three integers
    public static int[] findSmallestAndLargest(int number1, int number2, int number3) {
        int smallest = Math.min(number1, Math.min(number2, number3));
        int largest = Math.max(number1, Math.max(number2, number3));
        int[] results = {smallest, largest};
        return results;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare array to hold the 3 user inputs
        int count = 3;
        int[] numbers = new int[count];

        // Take and validate input for 3 integers
        System.out.println("Enter " + count + " integers:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Please enter a valid integer.");
                input.next();
                i--;
                continue;
            }
            numbers[i] = input.nextInt();
        }

        // Call method to get smallest and largest values
        int[] minMax = findSmallestAndLargest(numbers[0], numbers[1], numbers[2]);
        int smallestIndex = 0;
        int largestIndex = 1;

        // Display the results
        System.out.println("Smallest number: " + minMax[smallestIndex]);
        System.out.println("Largest number: " + minMax[largestIndex]);

        // Close the Scanner Object
        input.close();
    }
}
