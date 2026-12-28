package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a weight entered in pounds to kilograms using the lab hint conversion factor.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class PoundsToKilogramsConverter {
    // Follows the lab hint literally (1 pound = 2.2 kg) rather than dividing by 2.20462.
    private static final double POUND_TO_KG_FACTOR = 2.2;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter weight in pounds: ");
            double weightInPounds = input.nextDouble();

            if (weightInPounds < 0.0) {
                System.out.println("Weight cannot be negative.");
                return;
            }

            double weightInKg = weightInPounds * POUND_TO_KG_FACTOR;
            System.out.println("The weight of the person in pound is " + weightInPounds
                    + " and in kg is " + weightInKg);
        }
    }
}
