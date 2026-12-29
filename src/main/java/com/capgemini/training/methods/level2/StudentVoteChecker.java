// Program to check voting eligibility for 10 students using StudentVoteChecker class
import java.util.Scanner;

public class StudentVoteChecker {
    // Method to validate age and determine whether a student can vote
    public boolean canStudentVote(int age) {
        int minValidAge = 0;
        int votingAge = 18;

        if (age < minValidAge) {
            return false;
        }
        return age >= votingAge;
    }

    public static void main(String[] args) {
        // Create a Scanner Object and StudentVoteChecker Object
        Scanner input = new Scanner(System.in);
        StudentVoteChecker voteChecker = new StudentVoteChecker();

        // Declare array to store ages of 10 students
        int numberOfStudents = 10;
        int minValidAge = 0;
        int[] studentAges = new int[numberOfStudents];

        // Take input and check voting eligibility for each student
        System.out.println("Enter the age of " + numberOfStudents + " students:");
        for (int i = 0; i < studentAges.length; i++) {
            System.out.print("Student " + (i + 1) + " age: ");

            // Validate integer input
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Please enter a valid integer age.");
                input.next();
                i--;
                continue;
            }

            studentAges[i] = input.nextInt();
            boolean eligible = voteChecker.canStudentVote(studentAges[i]);

            // Display eligibility result
            if (studentAges[i] < minValidAge) {
                System.out.println("Student " + (i + 1) + " (age " + studentAges[i] + "): Invalid age - cannot vote.");
            } else if (eligible) {
                System.out.println("Student " + (i + 1) + " (age " + studentAges[i] + "): Can vote.");
            } else {
                System.out.println("Student " + (i + 1) + " (age " + studentAges[i] + "): Cannot vote.");
            }
        }

        // Close the Scanner Object
        input.close();
    }
}
