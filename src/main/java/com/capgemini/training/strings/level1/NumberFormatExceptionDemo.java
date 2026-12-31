// Program to generate and handle NumberFormatException using Integer.parseInt()
import java.util.Scanner;

class NumberFormatExceptionDemo {
    // Method that generates NumberFormatException when text is not a valid integer
    public static void generateException(String text) {
        int number = Integer.parseInt(text);
        System.out.println("Parsed number: " + number);
    }

    // Method that handles NumberFormatException and generic RuntimeException
    public static void handleException(String text) {
        try {
            int number = Integer.parseInt(text);
            System.out.println("Valid integer parsed successfully: " + number);
        } catch (NumberFormatException exception) {
            System.out.println("Caught NumberFormatException: '" + text + "' is not a valid integer.");
            System.out.println("Exception details: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.out.println("Caught RuntimeException: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input as a string (try entering non-numeric text like "abc")
            System.out.print("Enter a value to parse as integer: ");
            String text = input.nextLine();

            // Step 1 (unhandled call — uncomment to observe abrupt termination on invalid text):
            // generateException(text);

            // Step 2 (handled call):
            System.out.println("\nDemonstrating NumberFormatException handling:");
            handleException(text);
            System.out.println("Program continued cleanly after handling the exception.");
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
