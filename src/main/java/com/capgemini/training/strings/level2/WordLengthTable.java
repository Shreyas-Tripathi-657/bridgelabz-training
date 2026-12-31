// Program to split text into words and display each word with its length from a 2D String array
import java.util.Scanner;

class WordLengthTable {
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

    // Method to split text into non-empty words using charAt() (handles multiple/leading/trailing spaces)
    public static String[] splitTextIntoWords(String text) {
        char space = ' ';
        int textLength = findStringLength(text);

        // First pass: count words
        int wordCount = 0;
        boolean inWord = false;
        for (int i = 0; i < textLength; i++) {
            if (text.charAt(i) != space && !inWord) {
                wordCount++;
                inWord = true;
            } else if (text.charAt(i) == space) {
                inWord = false;
            }
        }

        // Second pass: extract words into array
        String[] words = new String[wordCount];
        int wordIndex = 0;
        int i = 0;
        while (i < textLength) {
            while (i < textLength && text.charAt(i) == space) {
                i++;
            }
            if (i >= textLength) {
                break;
            }
            StringBuilder word = new StringBuilder();
            while (i < textLength && text.charAt(i) != space) {
                word.append(text.charAt(i));
                i++;
            }
            words[wordIndex] = word.toString();
            wordIndex++;
        }
        return words;
    }

    // Method to build a 2D String array storing {word, String.valueOf(length)}
    public static String[][] buildWordLengthTable(String[] words) {
        int columns = 2;
        int wordCol = 0;
        int lengthCol = 1;
        String[][] table = new String[words.length][columns];

        for (int i = 0; i < words.length; i++) {
            int length = findStringLength(words[i]);
            table[i][wordCol] = words[i];
            table[i][lengthCol] = String.valueOf(length);
        }
        return table;
    }

    // Method to display the 2D array in tabular format converting lengths to Integer
    public static void displayWordLengthTable(String[][] table) {
        int wordCol = 0;
        int lengthCol = 1;
        System.out.println("\nWord\t\tLength");
        System.out.println("----------------------");
        for (int i = 0; i < table.length; i++) {
            int lengthValue = Integer.parseInt(table[i][lengthCol]);
            System.out.printf("%-15s %d%n", table[i][wordCol], lengthValue);
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take full-line user input
            System.out.print("Enter a line of text: ");
            String text = input.nextLine();

            String[] words = splitTextIntoWords(text);
            if (words.length == 0) {
                System.out.println("No words found in the input.");
                return;
            }

            String[][] wordLengthTable = buildWordLengthTable(words);
            displayWordLengthTable(wordLengthTable);
        } catch (NumberFormatException exception) {
            System.err.println("Error parsing word length: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
