// UnitConvertor utility program (Part 3 - Q6): temperature, weight, and volume conversions
import java.util.Scanner;

class UnitConvertorTemperatureWeightVolume {
    // Convert Fahrenheit to Celsius
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        double freezingPointF = 32.0;
        double scaleRatio = 5.0 / 9.0;
        return (fahrenheit - freezingPointF) * scaleRatio;
    }

    // Convert Celsius to Fahrenheit
    public static double convertCelsiusToFahrenheit(double celsius) {
        double freezingPointF = 32.0;
        double scaleRatio = 9.0 / 5.0;
        return (celsius * scaleRatio) + freezingPointF;
    }

    // Convert pounds to kilograms
    public static double convertPoundsToKilograms(double pounds) {
        double pounds2kilograms = 0.453592;
        return pounds * pounds2kilograms;
    }

    // Convert kilograms to pounds
    public static double convertKilogramsToPounds(double kilograms) {
        double kilograms2pounds = 2.20462;
        return kilograms * kilograms2pounds;
    }

    // Convert gallons to liters
    public static double convertGallonsToLiters(double gallons) {
        double gallons2liters = 3.78541;
        return gallons * gallons2liters;
    }

    // Convert liters to gallons (corrected OCR factor 0.264172)
    public static double convertLitersToGallons(double liters) {
        double liters2gallons = 0.264172;
        return liters * liters2gallons;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variable for non-negative weight and volume
        double minNonNegativeValue = 0.0;

        // Display menu options
        System.out.println("Unit Convertor (Q6):");
        System.out.println("1. Fahrenheit to Celsius");
        System.out.println("2. Celsius to Fahrenheit");
        System.out.println("3. Pounds to Kilograms");
        System.out.println("4. Kilograms to Pounds");
        System.out.println("5. Gallons to Liters");
        System.out.println("6. Liters to Gallons");
        System.out.print("Choose an option (1-6): ");

        // Validate menu choice
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a choice from 1 to 6.");
            input.close();
            System.exit(0);
        }
        int choice = input.nextInt();
        if (choice < 1 || choice > 6) {
            System.err.println("Invalid Option. Please select a number between 1 and 6.");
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

        // Weight and volume options (3-6) cannot be negative
        if (choice >= 3 && value < minNonNegativeValue) {
            System.err.println("Invalid Value. Weight and volume cannot be negative.");
            input.close();
            System.exit(0);
        }

        // Perform the selected conversion and display result
        switch (choice) {
            case 1:
                System.out.printf("%.2f F = %.2f C%n", value, convertFahrenheitToCelsius(value));
                break;
            case 2:
                System.out.printf("%.2f C = %.2f F%n", value, convertCelsiusToFahrenheit(value));
                break;
            case 3:
                System.out.printf("%.4f pounds = %.4f kg%n", value, convertPoundsToKilograms(value));
                break;
            case 4:
                System.out.printf("%.4f kg = %.4f pounds%n", value, convertKilogramsToPounds(value));
                break;
            case 5:
                System.out.printf("%.4f gallons = %.4f liters%n", value, convertGallonsToLiters(value));
                break;
            case 6:
                System.out.printf("%.4f liters = %.4f gallons%n", value, convertLitersToGallons(value));
                break;
            default:
                System.err.println("Invalid Option.");
                break;
        }

        // Close the Scanner Object
        input.close();
    }
}
