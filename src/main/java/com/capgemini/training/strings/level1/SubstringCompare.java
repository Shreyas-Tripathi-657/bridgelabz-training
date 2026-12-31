// Program to create a substring using charAt(), compare with String.substring(), and display results
import java.util.Scanner;

class SubstringCompare {
    // Method to create a substring from startIndex (inclusive) to endIndex (exclusive) using charAt()
    public static String createSubstringUsingCharAt(String text, int startIndex, int endIndex) {
        StringBuilder result = new StringBuilder();
        for (int i = startIndex; i < endIndex; i++) {
            result.append(text.charAt(i));
        }
        return result.toString();
    }

    // Method to compare two strings using charAt()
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

    // Method to validate substring index boundaries
    public static boolean areIndexesValid(String text, int startIndex, int endIndex) {
        int minIndex = 0;
        return startIndex >= minIndex && endIndex <= text.length() && startIndex <= endIndex;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input for text
            System.out.print("Enter a string: ");
            String text = input.next();

            // Take and validate start index
            System.out.print("Enter start index (0 to " + text.length() + "): ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid Input. Start index must be an integer.");
                return;
            }
            int startIndex = input.nextInt();

            // Take and validate end index
            System.out.print("Enter end index (" + startIndex + " to " + text.length() + "): ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid Input. End index must be an integer.");
                return;
            }
            int endIndex = input.nextInt();

            if (!areIndexesValid(text, startIndex, endIndex)) {
                System.err.println("Invalid Indexes. Require 0 <= startIndex <= endIndex <= " + text.length() + ".");
                return;
            }

            // Generate substrings using both custom and built-in methods
            String customSubstring = createSubstringUsingCharAt(text, startIndex, endIndex);
            String builtInSubstring = text.substring(startIndex, endIndex);
            boolean areEqual = compareStringsUsingCharAt(customSubstring, builtInSubstring);

            // Display results
            System.out.println("\nSubstring using charAt(): " + customSubstring);
            System.out.println("Substring using substring(): " + builtInSubstring);
            System.out.println("Both substrings are equal: " + areEqual);
        } catch (IndexOutOfBoundsException exception) {
            System.err.println("Index error: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.err.println("Unexpected error: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
