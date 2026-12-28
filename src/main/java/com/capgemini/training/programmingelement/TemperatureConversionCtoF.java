package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a temperature entered in Celsius to Fahrenheit.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class TemperatureConversionCtoF {
    private static final double SCALE_NUMERATOR = 9.0;
    private static final double SCALE_DENOMINATOR = 5.0;
    private static final double FAHRENHEIT_OFFSET = 32.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter temperature in Celsius: ");
            double celsius = input.nextDouble();

            double fahrenheitResult = (celsius * SCALE_NUMERATOR / SCALE_DENOMINATOR) + FAHRENHEIT_OFFSET;
            System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");
        }
    }
}
