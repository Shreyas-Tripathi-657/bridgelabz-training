// Program to display possible handshakes among numberOfStudents using combination formula (Q3)
import java.util.Scanner;

class StudentHandshakes {
    // Method to compute the number of possible handshakes using n * (n - 1) / 2
    public long calculatePossibleHandshakes(int numberOfStudents) {
        long divisor = 2L;
        long possibleHandshakes = ((long) numberOfStudents * (numberOfStudents - 1)) / divisor;
        return possibleHandshakes;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variable
        int minStudents = 0;

        // Take and validate input for numberOfStudents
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

        // Compute possible handshakes using the method
        StudentHandshakes calculator = new StudentHandshakes();
        long handshakes = calculator.calculatePossibleHandshakes(numberOfStudents);

        // Display the number of possible handshakes
        System.out.println("Number of possible handshakes: " + handshakes);

        // Close the Scanner Object
        input.close();
    }
}
