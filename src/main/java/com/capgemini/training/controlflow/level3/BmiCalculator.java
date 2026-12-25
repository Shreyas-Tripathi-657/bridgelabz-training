package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Computes Body Mass Index (BMI) from weight in kg and height in cm and classifies weight status.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class BmiCalculator {
    private static final double CM_PER_METER = 100.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter weight in kg: ");
            double weightKg = input.nextDouble();
            System.out.print("Enter height in cm: ");
            double heightCm = input.nextDouble();

            if (weightKg <= 0.0 || heightCm <= 0.0) {
                System.out.println("Weight and height must be positive values.");
                return;
            }

            double heightMeters = heightCm / CM_PER_METER;
            double bmi = weightKg / (heightMeters * heightMeters);
            String status = determineWeightStatus(bmi);

            System.out.printf("BMI: %.2f kg/m^2%n", bmi);
            System.out.println("Status: " + status);
        }
    }

    private static String determineWeightStatus(double bmi) {
        // Use half-open upper bounds so values between 18.4-18.5, 24.9-25.0, and 39.9-40.0 map cleanly.
        if (bmi <= 18.4) {
            return "Underweight";
        } else if (bmi < 25.0) {
            return "Normal";
        } else if (bmi < 40.0) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}
