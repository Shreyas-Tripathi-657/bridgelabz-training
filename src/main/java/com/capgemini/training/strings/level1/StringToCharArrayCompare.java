// Program to extract characters from a string without toCharArray() and compare against toCharArray()
import java.util.Scanner;

class StringToCharArrayCompare {
    // Method to convert a string to a char array without using toCharArray()
    public static char[] getCharactersFromString(String text) {
        char[] characters = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }
        return characters;
    }

    // Method to compare two character arrays (char[] matches the return type of String.toCharArray())
    public static boolean compareCharArrays(char[] firstArray, char[] secondArray) {
        if (firstArray.length != secondArray.length) {
            return false;
        }
        for (int i = 0; i < firstArray.length; i++) {
            if (firstArray[i] != secondArray[i]) {
                return false;
            }
        }
        return true;
    }

    // Method to print a character array
    public static void displayCharArray(String label, char[] characters) {
        System.out.print(label);
        for (int i = 0; i < characters.length; i++) {
            System.out.print(characters[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input using next()
            System.out.print("Enter a word: ");
            String text = input.next();

            // Obtain char arrays using user-defined and built-in methods
            char[] customChars = getCharactersFromString(text);
            char[] builtInChars = text.toCharArray();
            boolean areEqual = compareCharArrays(customChars, builtInChars);

            // Display results
            displayCharArray("Characters (user-defined method): ", customChars);
            displayCharArray("Characters (toCharArray() method): ", builtInChars);
            System.out.println("Both character arrays are equal: " + areEqual);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
