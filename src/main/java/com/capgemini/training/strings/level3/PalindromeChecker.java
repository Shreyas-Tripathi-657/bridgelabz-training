// Program to check whether a text is a palindrome using iterative, recursive, and char-array approaches
import java.util.Scanner;

class PalindromeChecker {
    // Logic 1: Iterative comparison from start and end using charAt()
    public static boolean isPalindromeIterative(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    // Logic 2: Recursive comparison from start and end using charAt()
    public static boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) {
            return true;
        }
        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }
        return isPalindromeRecursive(text, start + 1, end - 1);
    }

    // Helper for Logic 3: Reverse a string into a char array using charAt()
    public static char[] reverseStringToCharArray(String text) {
        char[] reversed = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            reversed[i] = text.charAt(text.length() - 1 - i);
        }
        return reversed;
    }

    // Logic 3: Compare original char array (toCharArray()) with reversed char array
    public static boolean isPalindromeCharArray(String text) {
        char[] original = text.toCharArray();
        char[] reversed = reverseStringToCharArray(text);

        for (int i = 0; i < original.length; i++) {
            if (original[i] != reversed[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input line
            System.out.print("Enter a text to check palindrome: ");
            String text = input.nextLine();

            boolean iterativeResult = isPalindromeIterative(text);
            boolean recursiveResult = isPalindromeRecursive(text, 0, text.length() - 1);
            boolean charArrayResult = isPalindromeCharArray(text);

            // Display results from all three logics
            System.out.println("\nPalindrome Check Results for '" + text + "':");
            System.out.println("Logic 1 (Iterative):  " + iterativeResult);
            System.out.println("Logic 2 (Recursive):  " + recursiveResult);
            System.out.println("Logic 3 (Char Array): " + charArrayResult);
        } catch (StackOverflowError error) {
            System.err.println("Text is too long for recursive palindrome checking.");
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
