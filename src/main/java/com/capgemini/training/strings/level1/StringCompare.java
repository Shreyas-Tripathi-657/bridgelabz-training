// Program to compare two strings using charAt() and verify against String.equals()
import java.util.Scanner;

class StringCompare {
    // Method to compare two strings character by character using charAt()
    public static boolean compareStringsUsingCharAt(String firstText, String secondText) {
        if (firstText.length() != secondText.length()) {
            return false;
        }
        for (int i = 0; i < firstText.length(); i++) {
            if (firstText.charAt(i) != secondText.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    // Method to display the comparison results
    public static void displayResults(String firstText, String secondText, boolean customResult, boolean builtInResult) {
        System.out.println("\nFirst string: " + firstText);
        System.out.println("Second string: " + secondText);
        System.out.println("Result using charAt(): " + customResult);
        System.out.println("Result using equals(): " + builtInResult);
        System.out.println("Both methods agree: " + (customResult == builtInResult));
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input for two strings using next()
            System.out.print("Enter the first string: ");
            String firstText = input.next();

            System.out.print("Enter the second string: ");
            String secondText = input.next();

            // Compare using both custom charAt() method and built-in equals()
            boolean customResult = compareStringsUsingCharAt(firstText, secondText);
            boolean builtInResult = firstText.equals(secondText);

            // Display results
            displayResults(firstText, secondText, customResult, builtInResult);
        } catch (RuntimeException exception) {
            System.err.println("Error reading input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
