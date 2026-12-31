// Program to find the first non-repeating character in a string using an ASCII frequency array
import java.util.Scanner;

class FirstNonRepeatingCharacter {
    // Method to find the first non-repeating ASCII character using charAt() (returns '\0' if none)
    public static char findFirstNonRepeatingChar(String text) {
        int asciiSize = 256;
        int[] frequency = new int[asciiSize];

        // First loop: count frequency of each ASCII character
        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            if (currentChar < asciiSize) {
                frequency[currentChar]++;
            }
        }

        // Second loop: find the first character with frequency equal to 1
        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            if (currentChar < asciiSize && frequency[currentChar] == 1) {
                return currentChar;
            }
        }
        return '\0';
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

            char result = findFirstNonRepeatingChar(text);
            if (result == '\0') {
                System.out.println("No non-repeating ASCII character found.");
            } else {
                String displayChar = (result == ' ') ? "<space>" : String.valueOf(result);
                System.out.println("First non-repeating character: " + displayChar);
            }
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
