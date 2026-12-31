// Program to check whether two texts are anagrams using ASCII character frequency arrays
import java.util.Scanner;

class AnagramChecker {
    // Method to check whether two texts are anagrams by comparing character frequencies
    public static boolean areAnagrams(String firstText, String secondText) {
        if (firstText.length() != secondText.length()) {
            return false;
        }

        int asciiSize = 256;
        int[] firstFreq = new int[asciiSize];
        int[] secondFreq = new int[asciiSize];

        // Count character frequencies in both texts
        for (int i = 0; i < firstText.length(); i++) {
            char firstChar = firstText.charAt(i);
            char secondChar = secondText.charAt(i);
            if (firstChar >= asciiSize || secondChar >= asciiSize) {
                throw new IllegalArgumentException("Input contains non-ASCII character outside range 0-255.");
            }
            firstFreq[firstChar]++;
            secondFreq[secondChar]++;
        }

        // Compare frequencies for all ASCII characters
        for (int i = 0; i < asciiSize; i++) {
            if (firstFreq[i] != secondFreq[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input for two strings
            System.out.print("Enter the first text: ");
            String firstText = input.nextLine();

            System.out.print("Enter the second text: ");
            String secondText = input.nextLine();

            // Check and display anagram result
            boolean result = areAnagrams(firstText, secondText);
            System.out.println("Are '" + firstText + "' and '" + secondText + "' anagrams? " + result);
        } catch (IllegalArgumentException exception) {
            System.err.println("Invalid Input: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
