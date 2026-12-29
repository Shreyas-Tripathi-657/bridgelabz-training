// Program to check whether a given year (>= 1582) is a Leap Year using a method
import java.util.Scanner;

class LeapYearChecker {
    // Method to check Gregorian leap year rules
    public boolean isLeapYear(int year) {
        int four = 4;
        int hundred = 100;
        int fourHundred = 400;
        int zero = 0;

        return (year % four == zero && year % hundred != zero) || (year % fourHundred == zero);
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare Gregorian calendar start year
        int gregorianStartYear = 1582;

        // Take and validate year input
        System.out.print("Enter a year (>= " + gregorianStartYear + "): ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer year.");
            input.close();
            System.exit(0);
        }
        int year = input.nextInt();
        if (year < gregorianStartYear) {
            System.err.println("Invalid Year. The LeapYear program only works for year >= " + gregorianStartYear + ".");
            input.close();
            System.exit(0);
        }

        // Check leap year status and display result
        LeapYearChecker checker = new LeapYearChecker();
        if (checker.isLeapYear(year)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        // Close the Scanner Object
        input.close();
    }
}
