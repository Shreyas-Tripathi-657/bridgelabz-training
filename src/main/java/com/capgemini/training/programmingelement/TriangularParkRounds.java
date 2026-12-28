package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates how many rounds around a triangular park are needed to run 5 km.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class TriangularParkRounds {
    private static final int TARGET_DISTANCE_KM = 5;
    private static final double METERS_PER_KM = 1000.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter side 1 of the triangular park (in meters): ");
            double side1 = input.nextDouble();
            System.out.print("Enter side 2 of the triangular park (in meters): ");
            double side2 = input.nextDouble();
            System.out.print("Enter side 3 of the triangular park (in meters): ");
            double side3 = input.nextDouble();

            if (side1 <= 0.0 || side2 <= 0.0 || side3 <= 0.0) {
                System.out.println("All side lengths must be positive.");
                return;
            }

            double perimeter = side1 + side2 + side3;
            double totalDistanceMeters = TARGET_DISTANCE_KM * METERS_PER_KM;
            double totalRounds = totalDistanceMeters / perimeter;

            System.out.println("The total number of rounds the athlete will run is "
                    + totalRounds + " to complete " + TARGET_DISTANCE_KM + " km");
        }
    }
}
