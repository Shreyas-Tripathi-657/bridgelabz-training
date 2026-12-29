// Program to check whether a user-entered integer is positive, negative, or zero using a method
import java.util.Scanner;

class NumberSignChecker {
    // Method to return -1 for negative, 1 for positive, and 0 for zero
    public int checkNumberSign(int number) {
        int zeroValue = 0;
        if (number < zeroValue) {
            return -1;
        } else if (number > zeroValue) {
            return 1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take and validate integer input
        System.out.print("Enter an integer: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int number = input.nextInt();

        // Call method to determine sign code
        NumberSignChecker checker = new NumberSignChecker();
        int signCode = checker.checkNumberSign(number);

        // Display both the return code and its meaning
        System.out.println("Return code: " + signCode);
        if (signCode == 1) {
            System.out.println(number + " is a positive number.");
        } else if (signCode == -1) {
            System.out.println(number + " is a negative number.");
        } else {
            System.out.println("The number is zero.");
        }

        // Close the Scanner Object
        input.close();
    }
}
