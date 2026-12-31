// Program to find character frequencies using a unique characters method and return a 2D String array
import java.util.Scanner;

class CharacterFrequencyUnique {
    // Method to find unique characters using nested loops and charAt()
    public static char[] findUniqueCharacters(String text) {
        int textLength = text.length();
        char[] tempUnique = new char[textLength];
        int uniqueCount = 0;

        for (int i = 0; i < textLength; i++) {
            char currentChar = text.charAt(i);
            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == currentChar) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                tempUnique[uniqueCount] = currentChar;
                uniqueCount++;
            }
        }

        char[] uniqueChars = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            uniqueChars[i] = tempUnique[i];
        }
        return uniqueChars;
    }

    // Method to find frequencies of unique characters and return 2D String array
    public static String[][] findCharacterFrequencies(String text) {
        int asciiSize = 256;
        int[] frequency = new int[asciiSize];

        // Count ASCII character frequencies
        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            if (currentChar < asciiSize) {
                frequency[currentChar]++;
            }
        }

        // Get unique characters and store each with its frequency
        char[] uniqueChars = findUniqueCharacters(text);
        String[][] result = new String[uniqueChars.length][2];
        int validCount = 0;

        for (int i = 0; i < uniqueChars.length; i++) {
            char currentChar = uniqueChars[i];
            if (currentChar < asciiSize) {
                result[validCount][0] = String.valueOf(currentChar);
                result[validCount][1] = String.valueOf(frequency[currentChar]);
                validCount++;
            }
        }

        // Trim array if any non-ASCII characters were skipped
        if (validCount < result.length) {
            String[][] trimmed = new String[validCount][2];
            for (int i = 0; i < validCount; i++) {
                trimmed[i] = result[i];
            }
            return trimmed;
        }
        return result;
    }

    // Method to display the 2D character frequency table
    public static void displayFrequencies(String[][] table) {
        System.out.println("\nCharacter\tFrequency");
        System.out.println("-------------------------");
        for (int i = 0; i < table.length; i++) {
            String displayChar = table[i][0].equals(" ") ? "<space>" : table[i][0];
            System.out.printf("%-15s %s%n", displayChar, table[i][1]);
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input line
            System.out.print("Enter a string: ");
            String text = input.nextLine();

            if (text.length() == 0) {
                System.out.println("Empty string entered.");
                return;
            }

            String[][] frequencyTable = findCharacterFrequencies(text);
            displayFrequencies(frequencyTable);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
