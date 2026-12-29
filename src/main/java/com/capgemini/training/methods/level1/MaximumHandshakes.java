// Program to calculate the maximum number of handshakes among N students using a method (Q2)
import java.util.Scanner;

class MaximumHandshakes {
    // Method to compute maximum handshakes using the combination formula n * (n - 1) / 2
    public long calculateMaximumHandshakes(int numberOfStudents) {
        long divisor = 2L;
        long handshakes = ((long) numberOfStudents * (numberOfStudents - 1)) / divisor;
        return handshakes;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variable
        int minStudents = 0;

        // Take and validate number of students input
        System.out.print("Enter the number of students: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int numberOfStudents = input.nextInt();
        if (numberOfStudents < minStudents) {
            System.err.println("Invalid Number. Number of students cannot be negative.");
            input.close();
            System.exit(0);
        }

        // Create object and compute maximum handshakes
        MaximumHandshakes handshakeCalculator = new MaximumHandshakes();
        long maxHandshakes = handshakeCalculator.calculateMaximumHandshakes(numberOfStudents);

        // Display the result
        System.out.println("The maximum number of possible handshakes among " + numberOfStudents + " students is: " + maxHandshakes);

        // Close the Scanner Object
        input.close();
    }
}
