// Program to split text into words and find the shortest and longest words
import java.util.Scanner;

class ShortestAndLongestWords {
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

    // Method to split text into non-empty words using charAt()
    public static String[] splitTextIntoWords(String text) {
        char space = ' ';
        int textLength = findStringLength(text);

        // Count words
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

        // Extract words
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

    // Method to build 2D array of {word, String.valueOf(length)}
    public static String[][] buildWordLengthTable(String[] words) {
        int columns = 2;
        String[][] table = new String[words.length][columns];
        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findStringLength(words[i]));
        }
        return table;
    }

    // Method to find row indexes of shortest and longest words in the 2D table
    public static int[] findShortestAndLongestIndexes(String[][] wordLengthTable) {
        int lengthCol = 1;
        int shortestIndex = 0;
        int longestIndex = 0;
        int shortestLength = Integer.parseInt(wordLengthTable[0][lengthCol]);
        int longestLength = shortestLength;

        for (int i = 1; i < wordLengthTable.length; i++) {
            int currentLength = Integer.parseInt(wordLengthTable[i][lengthCol]);
            if (currentLength < shortestLength) {
                shortestLength = currentLength;
                shortestIndex = i;
            }
            if (currentLength > longestLength) {
                longestLength = currentLength;
                longestIndex = i;
            }
        }
        return new int[]{shortestIndex, longestIndex};
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take full-line user input
            System.out.print("Enter a sentence: ");
            String text = input.nextLine();

            String[] words = splitTextIntoWords(text);
            if (words.length == 0) {
                System.out.println("No words found in the input.");
                return;
            }

            String[][] table = buildWordLengthTable(words);
            int[] indexes = findShortestAndLongestIndexes(table);
            int shortestIdx = indexes[0];
            int longestIdx = indexes[1];

            // Display results
            System.out.println("\nShortest word: " + table[shortestIdx][0] + " (length: " + table[shortestIdx][1] + ")");
            System.out.println("Longest word:  " + table[longestIdx][0] + " (length: " + table[longestIdx][1] + ")");
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
