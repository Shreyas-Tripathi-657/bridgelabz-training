// UnitConvertor utility program (Part 2 - Q5): yards/feet, meters/inches, inches/cm conversions
import java.util.Scanner;

class UnitConvertorYardsInches {
    // Convert yards to feet
    public static double convertYardsToFeet(double yards) {
        double yards2feet = 3.0;
        return yards * yards2feet;
    }

    // Convert feet to yards (corrected OCR factor 0.333333)
    public static double convertFeetToYards(double feet) {
        double feet2yards = 0.333333;
        return feet * feet2yards;
    }

    // Convert meters to inches
    public static double convertMetersToInches(double meters) {
        double meters2inches = 39.3701;
        return meters * meters2inches;
    }

    // Convert inches to meters
    public static double convertInchesToMeters(double inches) {
        double inches2meters = 0.0254;
        return inches * inches2meters;
    }

    // Convert inches to centimeters
    public static double convertInchesToCm(double inches) {
        double inches2cm = 2.54;
        return inches * inches2cm;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variable
        double minLength = 0.0;

        // Display menu options
        System.out.println("Unit Convertor (Q5):");
        System.out.println("1. Yards to Feet");
        System.out.println("2. Feet to Yards");
        System.out.println("3. Meters to Inches");
        System.out.println("4. Inches to Meters");
        System.out.println("5. Inches to Centimeters");
        System.out.print("Choose an option (1-5): ");

        // Validate menu choice
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a choice from 1 to 5.");
            input.close();
            System.exit(0);
        }
        int choice = input.nextInt();
        if (choice < 1 || choice > 5) {
            System.err.println("Invalid Option. Please select a number between 1 and 5.");
            input.close();
            System.exit(0);
        }

        // Take and validate numeric value
        System.out.print("Enter the value to convert: ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a valid numeric value.");
            input.close();
            System.exit(0);
        }
        double value = input.nextDouble();
        if (value < minLength) {
            System.err.println("Invalid Value. Length cannot be negative.");
            input.close();
            System.exit(0);
        }

        // Perform the selected conversion and display result
        switch (choice) {
            case 1:
                System.out.printf("%.4f yards = %.4f feet%n", value, convertYardsToFeet(value));
                break;
            case 2:
                System.out.printf("%.4f feet = %.4f yards%n", value, convertFeetToYards(value));
                break;
            case 3:
                System.out.printf("%.4f meters = %.4f inches%n", value, convertMetersToInches(value));
                break;
            case 4:
                System.out.printf("%.4f inches = %.4f meters%n", value, convertInchesToMeters(value));
                break;
            case 5:
                System.out.printf("%.4f inches = %.4f cm%n", value, convertInchesToCm(value));
                break;
            default:
                System.err.println("Invalid Option.");
                break;
        }

        // Close the Scanner Object
        input.close();
    }
}
