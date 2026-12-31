// Program to convert text to uppercase using ASCII charAt() logic and compare with toUpperCase()
import java.util.Scanner;

class ManualUppercaseCompare {
    // Method to convert lowercase ASCII letters to uppercase using difference of 32
    public static String convertToUppercase(String text) {
        int lowercaseA = 'a';
        int lowercaseZ = 'z';
        int asciiDiff = 32;
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            if (currentChar >= lowercaseA && currentChar <= lowercaseZ) {
                result.append((char) (currentChar - asciiDiff));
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
            String customUpper = convertToUppercase(text);
            String builtInUpper = text.toUpperCase();
            boolean areEqual = compareStringsUsingCharAt(customUpper, builtInUpper);

            // Display results
            System.out.println("\nManual Uppercase:   " + customUpper);
            System.out.println("Built-in Uppercase: " + builtInUpper);
            System.out.println("Both results match: " + areEqual);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
