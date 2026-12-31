// Program to generate random 2-digit student ages and display voting eligibility in a 2D String table
import java.util.Scanner;

class StudentVotingRandomAges {
    // Method to generate random 2-digit ages (10 to 99) for n students
    public static int[] generateRandomAges(int numberOfStudents) {
        int minAge = 10;
        int ageRange = 90;
        int[] ages = new int[numberOfStudents];

        for (int i = 0; i < ages.length; i++) {
            ages[i] = (int) (Math.random() * ageRange) + minAge;
        }
        return ages;
    }

    // Method to evaluate voting eligibility and return 2D String array of {age, canVote}
    public static String[][] checkVotingEligibility(int[] ages) {
        int columns = 2;
        int minValidAge = 0;
        int votingAge = 18;
        String[][] results = new String[ages.length][columns];

        for (int i = 0; i < ages.length; i++) {
            int currentAge = ages[i];
            boolean canVote;
            if (currentAge < minValidAge) {
                canVote = false;
            } else {
                canVote = currentAge >= votingAge;
            }
            results[i][0] = String.valueOf(currentAge);
            results[i][1] = String.valueOf(canVote);
        }
        return results;
    }

    // Method to display the 2D array in tabular format
    public static void displayEligibilityTable(String[][] table) {
        System.out.println("\nStudent\tAge\tCan Vote");
        System.out.println("----------------------------");
        for (int i = 0; i < table.length; i++) {
            System.out.printf("%d\t%s\t%s%n", (i + 1), table[i][0], table[i][1]);
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);
        int minStudents = 1;

        try {
            // Take and validate number of students (e.g., 10)
            System.out.print("Enter the number of students (e.g., 10): ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid Input. Please enter a valid integer.");
                return;
            }
            int numberOfStudents = input.nextInt();
            if (numberOfStudents < minStudents) {
                System.err.println("Invalid Number. Number of students must be at least 1.");
                return;
            }

            // Generate ages, evaluate eligibility, and display table
            int[] ages = generateRandomAges(numberOfStudents);
            String[][] eligibilityTable = checkVotingEligibility(ages);
            displayEligibilityTable(eligibilityTable);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
