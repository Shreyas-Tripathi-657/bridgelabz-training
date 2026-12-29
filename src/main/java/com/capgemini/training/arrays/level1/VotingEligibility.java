// Program to take input for the age of 10 students and check voting eligibility
import java.util.Scanner;

class VotingEligibility {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables and array for storing student ages
        int numberOfStudents = 10;
        int votingAge = 18;
        int minValidAge = 0;
        int[] studentAges = new int[numberOfStudents];

        // Take user input for the age of all 10 students
        System.out.println("Enter the age of " + numberOfStudents + " students:");
        for (int i = 0; i < studentAges.length; i++) {
            System.out.print("Student " + (i + 1) + " age: ");

            // Validate that the entered value is an integer
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Please enter a valid integer age.");
                input.next();
                i--;
                continue;
            }

            studentAges[i] = input.nextInt();
        }

        // Loop through the array and check voting eligibility for each student
        System.out.println("\nVoting Eligibility Results:");
        for (int i = 0; i < studentAges.length; i++) {
            int currentAge = studentAges[i];

            if (currentAge < minValidAge) {
                System.out.println("Invalid age: " + currentAge);
            } else if (currentAge >= votingAge) {
                System.out.println("The student with the age " + currentAge + " can vote.");
            } else {
                System.out.println("The student with the age " + currentAge + " cannot vote.");
            }
        }

        // Close the Scanner Object
        input.close();
    }
}
