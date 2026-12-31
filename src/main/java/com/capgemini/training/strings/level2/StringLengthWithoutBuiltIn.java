// Program to find the length of a string without using String.length()
import java.util.Scanner;

class StringLengthWithoutBuiltIn {
    // Method to find string length using infinite loop and catching StringIndexOutOfBoundsException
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

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Take user input using next()
            System.out.print("Enter a string: ");
            String text = input.next();

            // Compute length using both user-defined and built-in methods
            int customLength = findStringLength(text);
            int builtInLength = text.length();

            // Display results
            System.out.println("Length (user-defined method): " + customLength);
            System.out.println("Length (built-in length()):   " + builtInLength);
            System.out.println("Both lengths match: " + (customLength == builtInLength));
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
