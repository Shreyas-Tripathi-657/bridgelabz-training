// Program to find character frequencies using nested loops and toCharArray(), returning a 1D String array
import java.util.Scanner;

class CharacterFrequencyNestedLoops {
    // Method to compute character frequencies using nested loops
    // Note: Uses '\0' as the visited marker instead of '0' so literal digit '0' characters are counted accurately.
    public static String[] findCharacterFrequencies(String text) {
        char[] characters = text.toCharArray();
        int[] frequencies = new int[characters.length];
        char visitedMarker = '\0';

        // Outer and inner loops to count duplicates and mark visited slots
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] == visitedMarker) {
                continue;
            }
            frequencies[i] = 1;
            for (int j = i + 1; j < characters.length; j++) {
                if (characters[i] == characters[j]) {
                    frequencies[i]++;
                    characters[j] = visitedMarker;
                }
            }
        }

        // Count unique entries
        int entryCount = 0;
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != visitedMarker) {
                entryCount++;
            }
        }

        // Build 1D String array containing formatted character and frequency pairs
        String[] result = new String[entryCount];
        int index = 0;
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != visitedMarker) {
                String label = (characters[i] == ' ') ? "<space>" : String.valueOf(characters[i]);
                result[index] = label + " : " + frequencies[i];
                index++;
            }
        }
        return result;
    }

    // Method to display the 1D frequency result array
    public static void displayResults(String[] entries) {
        System.out.println("\nCharacter Frequencies:");
        for (int i = 0; i < entries.length; i++) {
            System.out.println(entries[i]);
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

            String[] frequencyEntries = findCharacterFrequencies(text);
            displayResults(frequencyEntries);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
