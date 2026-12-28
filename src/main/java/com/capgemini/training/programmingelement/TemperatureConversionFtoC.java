package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a temperature entered in Fahrenheit to Celsius.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class TemperatureConversionFtoC {
    private static final double SCALE_NUMERATOR = 5.0;
    private static final double SCALE_DENOMINATOR = 9.0;
    private static final double FAHRENHEIT_OFFSET = 32.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter temperature in Fahrenheit: ");
            double fahrenheit = input.nextDouble();

            double celsiusResult = (fahrenheit - FAHRENHEIT_OFFSET) * SCALE_NUMERATOR / SCALE_DENOMINATOR;
            System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");
        }
    }
}
