// Program to trim leading and trailing spaces using charAt() and compare with String.trim()
import java.util.Scanner;

class ManualTrimCompare {
    // Method to find trim start (inclusive) and end (exclusive) bounds matching String.trim()
    public static int[] findTrimBounds(String text) {
        int start = 0;
        int end = text.length();
        char spaceLimit = ' ';

        // Advance start past leading spaces/whitespace (<= 0x20)
        while (start < end && text.charAt(start) <= spaceLimit) {
            start++;
        }

        // Retreat end past trailing spaces/whitespace (<= 0x20)
        while (end > start && text.charAt(end - 1) <= spaceLimit) {
            end--;
        }

        return new int[]{start, end};
    }

    // Method to create a substring from start (inclusive) to end (exclusive) using charAt()
    public static String createSubstringUsingCharAt(String text, int start, int end) {
        StringBuilder result = new StringBuilder();
        for (int i = start; i < end; i++) {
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

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take full-line user input with leading/trailing spaces
            System.out.print("Enter text with leading/trailing spaces: ");
            String text = input.nextLine();

            int[] bounds = findTrimBounds(text);
            String manualTrimmed = createSubstringUsingCharAt(text, bounds[0], bounds[1]);
            String builtInTrimmed = text.trim();
            boolean areEqual = compareStringsUsingCharAt(manualTrimmed, builtInTrimmed);

            // Display results
            System.out.println("\nManual trim():   '" + manualTrimmed + "'");
            System.out.println("Built-in trim(): '" + builtInTrimmed + "'");
            System.out.println("Both trimmed strings match: " + areEqual);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
