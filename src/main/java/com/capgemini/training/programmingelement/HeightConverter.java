package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a height entered in centimeters into feet and remaining inches.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class HeightConverter {
    private static final double CM_PER_INCH = 2.54;
    private static final int INCHES_PER_FOOT = 12;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter your height in centimeters: ");
            double heightInCm = input.nextDouble();

            if (heightInCm < 0.0) {
                System.out.println("Height cannot be negative.");
                return;
            }

            double totalInches = heightInCm / CM_PER_INCH;
            int feet = (int) (totalInches / INCHES_PER_FOOT);
            double remainingInches = totalInches % INCHES_PER_FOOT;

            System.out.println("Your Height in cm is " + heightInCm + " while in feet is "
                    + feet + " and inches is " + remainingInches);
        }
    }
}
