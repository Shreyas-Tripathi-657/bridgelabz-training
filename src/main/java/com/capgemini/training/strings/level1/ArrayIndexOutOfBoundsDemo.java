// Program to generate and handle ArrayIndexOutOfBoundsException using an array of names
import java.util.Scanner;

class ArrayIndexOutOfBoundsDemo {
    // Method that generates ArrayIndexOutOfBoundsException by accessing names[names.length]
    public static void generateException(String[] names) {
        int invalidIndex = names.length;
        System.out.println("Name: " + names[invalidIndex]);
    }

    // Method that handles ArrayIndexOutOfBoundsException and generic RuntimeException
    public static void handleException(String[] names) {
        int invalidIndex = names.length;
        try {
            System.out.println("Name: " + names[invalidIndex]);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Caught ArrayIndexOutOfBoundsException for index " + invalidIndex + " on array length " + names.length + ".");
            System.out.println("Exception details: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.out.println("Caught RuntimeException: " + exception.getMessage());
        }
    }

    // Method to read validated names array from user
    public static String[] readNames(Scanner input) {
        int minCount = 1;
        System.out.print("Enter the number of names: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer count.");
            return new String[0];
        }
        int count = input.nextInt();
        input.nextLine();
        if (count < minCount) {
            System.err.println("Invalid Count. Must be at least 1.");
            return new String[0];
        }

        String[] names = new String[count];
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = input.nextLine();
        }
        return names;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        try {
            // Read array of names from user
            String[] names = readNames(input);
            if (names.length == 0) {
                return;
            }

            // Step 1 (unhandled call — uncomment to observe abrupt termination):
            // generateException(names);

            // Step 2 (handled call):
            System.out.println("\nDemonstrating ArrayIndexOutOfBoundsException handling:");
            handleException(names);
            System.out.println("Program continued cleanly after handling the exception.");
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
