// Program to demonstrate IllegalArgumentException handling with substring(start > end)
import java.util.Scanner;

class IllegalArgumentExceptionDemo {
    // Method that calls substring() with startIndex > endIndex
    // Note: In Java, String.substring(start > end) throws StringIndexOutOfBoundsException (a RuntimeException)
    // rather than IllegalArgumentException; both are handled cleanly below.
    public static void generateException(String text) {
        int startIndex = text.length() + 1;
        int endIndex = 0;
        String result = text.substring(startIndex, endIndex);
        System.out.println("Substring: " + result);
    }

    // Method that handles IllegalArgumentException and generic RuntimeException
    public static void handleException(String text) {
        int startIndex = text.length() + 1;
        int endIndex = 0;
        try {
            String result = text.substring(startIndex, endIndex);
            System.out.println("Substring: " + result);
        } catch (IllegalArgumentException exception) {
            System.out.println("Caught IllegalArgumentException: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.out.println("Caught RuntimeException (" + exception.getClass().getSimpleName() + "): " + exception.getMessage());
            System.out.println("Note: Java's String.substring() throws StringIndexOutOfBoundsException when start > end.");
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
            System.out.println("\nDemonstrating IllegalArgumentException / RuntimeException handling:");
            handleException(text);
            System.out.println("Program continued cleanly after handling the exception.");
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
