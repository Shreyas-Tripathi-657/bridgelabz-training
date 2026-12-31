// Program to count vowels and consonants in a string using ASCII case conversion and charAt()
import java.util.Scanner;

class VowelConsonantCounter {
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

    // Method to count vowels and consonants using charAt() and return {vowelCount, consonantCount}
    public static int[] countVowelsAndConsonants(String text) {
        int vowelCount = 0;
        int consonantCount = 0;

        for (int i = 0; i < text.length(); i++) {
            String type = classifyCharacter(text.charAt(i));
            if (type.equals("Vowel")) {
                vowelCount++;
            } else if (type.equals("Consonant")) {
                consonantCount++;
            }
        }
        return new int[]{vowelCount, consonantCount};
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input string
            System.out.print("Enter a line of text: ");
            String text = input.nextLine();

            // Count vowels and consonants
            int[] counts = countVowelsAndConsonants(text);
            int vowelIndex = 0;
            int consonantIndex = 1;

            // Display results
            System.out.println("Number of vowels: " + counts[vowelIndex]);
            System.out.println("Number of consonants: " + counts[consonantIndex]);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
