// Program to classify every character in a string as Vowel, Consonant, or Not a Letter in a tabular report
import java.util.Scanner;

class VowelConsonantTable {
    // Method to classify a character as "Vowel", "Consonant", or "Not a Letter"
    public static String classifyCharacter(char ch) {
        int uppercaseA = 'A';
        int uppercaseZ = 'Z';
        int lowercaseA = 'a';
        int lowercaseZ = 'z';
        int asciiDiff = 32;

        // Convert uppercase ASCII character to lowercase using ASCII offset
        if (ch >= uppercaseA && ch <= uppercaseZ) {
            ch = (char) (ch + asciiDiff);
        }

        if (ch >= lowercaseA && ch <= lowercaseZ) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                return "Vowel";
            }
            return "Consonant";
        }
        return "Not a Letter";
    }

    // Method to create a 2D array of {character, classification} using charAt()
    public static String[][] classifyAllCharacters(String text) {
        int columns = 2;
        String[][] table = new String[text.length()][columns];

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            table[i][0] = String.valueOf(currentChar);
            table[i][1] = classifyCharacter(currentChar);
        }
        return table;
    }

    // Method to display the 2D String array in a tabular format
    public static void displayTable(String[][] table) {
        System.out.println("\nCharacter\tType");
        System.out.println("----------------------------");
        for (int i = 0; i < table.length; i++) {
            String displayChar = table[i][0].equals(" ") ? "<space>" : table[i][0];
            System.out.printf("%-15s %s%n", displayChar, table[i][1]);
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input string
            System.out.print("Enter a string: ");
            String text = input.nextLine();

            if (text.length() == 0) {
                System.out.println("Empty string entered.");
                return;
            }

            String[][] classificationTable = classifyAllCharacters(text);
            displayTable(classificationTable);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
