// Program to find character frequencies in a string using an ASCII array and return a 2D array
import java.util.Scanner;

class CharacterFrequencyAscii {
    // Method to compute ASCII character frequencies and return 2D String array {character, frequency}
    public static String[][] findCharacterFrequencies(String text) {
        int asciiSize = 256;
        int[] frequency = new int[asciiSize];

        // Count frequency of each ASCII character
        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            if (currentChar < asciiSize) {
                frequency[currentChar]++;
            }
        }

        // Count distinct ASCII characters present
        int distinctCount = 0;
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                distinctCount++;
            }
        }

        // Store character and frequency in order of first appearance
        String[][] result = new String[distinctCount][2];
        int rowIndex = 0;
        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            if (currentChar < asciiSize && frequency[currentChar] > 0) {
                result[rowIndex][0] = String.valueOf(currentChar);
                result[rowIndex][1] = String.valueOf(frequency[currentChar]);
                frequency[currentChar] = 0;
                rowIndex++;
            }
        }
        return result;
    }

    // Method to display character frequencies in tabular format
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
