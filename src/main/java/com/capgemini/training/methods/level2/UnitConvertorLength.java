// UnitConvertor utility program (Part 1 - Q4): km/miles and meters/feet conversions
import java.util.Scanner;

class UnitConvertorLength {
    // Convert kilometers to miles (corrected OCR factor 0.621371)
    public static double convertKmToMiles(double km) {
        double km2miles = 0.621371;
        return km * km2miles;
    }

    // Convert miles to kilometers
    public static double convertMilesToKm(double miles) {
        double miles2km = 1.60934;
        return miles * miles2km;
    }

    // Convert meters to feet
    public static double convertMetersToFeet(double meters) {
        double meters2feet = 3.28084;
        return meters * meters2feet;
    }

    // Convert feet to meters
    public static double convertFeetToMeters(double feet) {
        double feet2meters = 0.3048;
        return feet * feet2meters;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variable
        double minLength = 0.0;

        // Display menu options
        System.out.println("Length Unit Convertor (Q4):");
        System.out.println("1. Kilometers to Miles");
        System.out.println("2. Miles to Kilometers");
        System.out.println("3. Meters to Feet");
        System.out.println("4. Feet to Meters");
        System.out.print("Choose an option (1-4): ");

        // Validate menu choice
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a choice from 1 to 4.");
            input.close();
            System.exit(0);
        }
        int choice = input.nextInt();
        if (choice < 1 || choice > 4) {
            System.err.println("Invalid Option. Please select a number between 1 and 4.");
            input.close();
            System.exit(0);
        }

        // Take and validate numeric length value
        System.out.print("Enter the length value: ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a valid numeric value.");
            input.close();
            System.exit(0);
        }
        double value = input.nextDouble();
        if (value < minLength) {
            System.err.println("Invalid Length. Value cannot be negative.");
            input.close();
            System.exit(0);
        }

        // Perform the selected conversion and display result
        switch (choice) {
            case 1:
                System.out.printf("%.4f km = %.4f miles%n", value, convertKmToMiles(value));
                break;
            case 2:
                System.out.printf("%.4f miles = %.4f km%n", value, convertMilesToKm(value));
                break;
            case 3:
                System.out.printf("%.4f meters = %.4f feet%n", value, convertMetersToFeet(value));
                break;
            case 4:
                System.out.printf("%.4f feet = %.4f meters%n", value, convertFeetToMeters(value));
                break;
            default:
                System.err.println("Invalid Option.");
                break;
        }

        // Close the Scanner Object
        input.close();
    }
}
