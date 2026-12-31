// Program to find all unique characters in a string using charAt() without String.length()
import java.util.Scanner;

class UniqueCharacters {
    // Method to find string length without using built-in length()
    public static int findStringLength(String text) {
        int count = 0;
        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException exception) {
                return count;
            }
        }
    }

    // Method to find unique characters using nested loops and charAt()
    public static char[] findUniqueCharacters(String text) {
        int textLength = findStringLength(text);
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

        // Copy into an exact-sized array
        char[] uniqueChars = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            uniqueChars[i] = tempUnique[i];
        }
        return uniqueChars;
    }

    // Method to display the unique characters
    public static void displayUniqueCharacters(char[] uniqueChars) {
        System.out.print("Unique characters (" + uniqueChars.length + "): ");
        for (int i = 0; i < uniqueChars.length; i++) {
            String displayChar = (uniqueChars[i] == ' ') ? "<space>" : String.valueOf(uniqueChars[i]);
            System.out.print(displayChar + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input line
            System.out.print("Enter a string: ");
            String text = input.nextLine();

            if (findStringLength(text) == 0) {
                System.out.println("Empty string entered.");
                return;
            }

            char[] uniqueChars = findUniqueCharacters(text);
            displayUniqueCharacters(uniqueChars);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
