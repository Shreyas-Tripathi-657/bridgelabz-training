package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a user-supplied distance in kilometers to miles.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class KmToMilesConverter {
    private static final double KM_PER_MILE = 1.6;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter distance in kilometers: ");
            double km = input.nextDouble();

            if (km < 0.0) {
                System.out.println("Distance cannot be negative.");
                return;
            }

            double miles = km / KM_PER_MILE;
            System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        }
    }
}
