// Program to split text into words without String.split() and compare with built-in split()
import java.util.Scanner;

class ManualSplitCompare {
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

    // Method to split text on single space characters using space-index array and charAt()
    public static String[] splitTextIntoWords(String text) {
        char space = ' ';
        int textLength = findStringLength(text);

        // Count spaces to determine number of words
        int spaceCount = 0;
        for (int i = 0; i < textLength; i++) {
            if (text.charAt(i) == space) {
                spaceCount++;
            }
        }

        // Store all space indexes in a 1D array
        int[] spaceIndexes = new int[spaceCount];
        int spaceArrayIndex = 0;
        for (int i = 0; i < textLength; i++) {
            if (text.charAt(i) == space) {
                spaceIndexes[spaceArrayIndex] = i;
                spaceArrayIndex++;
            }
        }

        // Extract words using space boundaries
        int wordCount = spaceCount + 1;
        String[] words = new String[wordCount];
        int startIndex = 0;
        for (int i = 0; i < wordCount; i++) {
            int endIndex = (i < spaceCount) ? spaceIndexes[i] : textLength;
            StringBuilder word = new StringBuilder();
            for (int j = startIndex; j < endIndex; j++) {
                word.append(text.charAt(j));
            }
            words[i] = word.toString();
            startIndex = endIndex + 1;
        }
        return words;
    }

    // Method to compare two String arrays element by element
    public static boolean compareStringArrays(String[] firstArray, String[] secondArray) {
        if (firstArray.length != secondArray.length) {
            return false;
        }
        for (int i = 0; i < firstArray.length; i++) {
            if (!firstArray[i].equals(secondArray[i])) {
                return false;
            }
        }
        return true;
    }

    // Method to display a String array
    public static void displayWords(String label, String[] words) {
        System.out.print(label);
        for (int i = 0; i < words.length; i++) {
            System.out.print("[" + words[i] + "] ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take full-line user input
            System.out.print("Enter a sentence: ");
            String text = input.nextLine();

            // Split using custom method and built-in split(" ", -1) to keep consistent trailing tokens
            String[] customWords = splitTextIntoWords(text);
            String[] builtInWords = text.split(" ", -1);
            boolean areEqual = compareStringArrays(customWords, builtInWords);

            // Display results
            displayWords("\nWords (custom method):    ", customWords);
            displayWords("Words (built-in split()): ", builtInWords);
            System.out.println("Both word arrays are equal: " + areEqual);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
