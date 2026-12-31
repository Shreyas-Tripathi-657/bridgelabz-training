// Program to convert text to lowercase using ASCII charAt() logic and compare with toLowerCase()
import java.util.Scanner;

class ManualLowercaseCompare {
    // Method to convert uppercase ASCII letters to lowercase using difference of 32
    public static String convertToLowercase(String text) {
        int uppercaseA = 'A';
        int uppercaseZ = 'Z';
        int asciiDiff = 32;
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            if (currentChar >= uppercaseA && currentChar <= uppercaseZ) {
                result.append((char) (currentChar + asciiDiff));
            } else {
                result.append(currentChar);
            }
        }
        return result.toString();
    }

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

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take full-line user input
            System.out.print("Enter a line of text: ");
            String text = input.nextLine();

            // Convert using manual ASCII method and built-in method
            String customLower = convertToLowercase(text);
            String builtInLower = text.toLowerCase();
            boolean areEqual = compareStringsUsingCharAt(customLower, builtInLower);

            // Display results
            System.out.println("\nManual Lowercase:   " + customLower);
            System.out.println("Built-in Lowercase: " + builtInLower);
            System.out.println("Both results match: " + areEqual);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
