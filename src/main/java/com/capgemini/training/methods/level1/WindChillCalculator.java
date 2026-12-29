// Program to calculate wind chill temperature using a method
import java.util.Scanner;

class WindChillCalculator {
    // Method to compute wind chill temperature from temperature (F) and wind speed (mph)
    public double calculateWindChill(double temperature, double windSpeed) {
        double constantBase = 35.74;
        double tempCoefficient = 0.6215;
        double windTempCoefficient = 0.4275;
        double windOffset = 35.75;
        double windExponent = 0.16;

        double windChill = constantBase
            + (tempCoefficient * temperature)
            + ((windTempCoefficient * temperature - windOffset) * Math.pow(windSpeed, windExponent));
        return windChill;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation and NWS guideline variables
        double minWindSpeed = 0.0;
        double standardMaxTemp = 50.0;
        double standardMinWind = 3.0;

        // Take and validate temperature input
        System.out.print("Enter temperature (in Fahrenheit): ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a numeric temperature.");
            input.close();
            System.exit(0);
        }
        double temperature = input.nextDouble();

        // Take and validate wind speed input
        System.out.print("Enter wind speed (in miles per hour): ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a numeric wind speed.");
            input.close();
            System.exit(0);
        }
        double windSpeed = input.nextDouble();
        if (windSpeed < minWindSpeed) {
            System.err.println("Invalid Wind Speed. Wind speed cannot be negative.");
            input.close();
            System.exit(0);
        }

        // Note if values fall outside the standard NWS wind chill range
        if (temperature > standardMaxTemp || windSpeed < standardMinWind) {
            System.out.println("Note: Standard NWS wind chill applies best for temperature <= 50 F and wind speed >= 3 mph.");
        }

        // Calculate and display wind chill temperature
        WindChillCalculator calculator = new WindChillCalculator();
        double windChill = calculator.calculateWindChill(temperature, windSpeed);
        System.out.printf("Wind Chill Temperature: %.2f F%n", windChill);

        // Close the Scanner Object
        input.close();
    }
}
