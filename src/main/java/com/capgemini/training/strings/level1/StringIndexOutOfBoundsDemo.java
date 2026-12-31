// Program to generate and handle StringIndexOutOfBoundsException
import java.util.Scanner;

class StringIndexOutOfBoundsDemo {
    // Method that generates StringIndexOutOfBoundsException by accessing index beyond length
    public static void generateException(String text) {
        int invalidIndex = text.length();
        char invalidChar = text.charAt(invalidIndex);
        System.out.println("Character: " + invalidChar);
    }

    // Method that handles StringIndexOutOfBoundsException using try-catch
    public static void handleException(String text) {
        int invalidIndex = text.length();
        try {
            char invalidChar = text.charAt(invalidIndex);
            System.out.println("Character: " + invalidChar);
        } catch (StringIndexOutOfBoundsException exception) {
            System.out.println("Caught StringIndexOutOfBoundsException for index " + invalidIndex + " on length " + text.length() + ".");
            System.out.println("Exception details: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.out.println("Caught RuntimeException: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input string
            System.out.print("Enter a string: ");
            String text = input.nextLine();

            // Step 1 (unhandled call — uncomment to observe abrupt termination):
            // generateException(text);

            // Step 2 (handled call):
            System.out.println("\nDemonstrating StringIndexOutOfBoundsException handling:");
            handleException(text);
            System.out.println("Program continued cleanly after handling the exception.");
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
