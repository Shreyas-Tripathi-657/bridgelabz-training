package com.capgemini.training.programmingelement;

/**
 * Converts a fixed distance of 10.8 km to miles using the lab hint conversion factor.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class DistanceConverter {
    // Follows the lab hint literally (1 km = 1.6 miles) rather than 1 mile = 1.60934 km.
    private static final double KM_TO_MILES_FACTOR = 1.6;

    public static void main(String[] args) {
        double distanceInKm = 10.8;
        double distanceInMiles = distanceInKm * KM_TO_MILES_FACTOR;

        System.out.println("The distance " + distanceInKm + " km in miles is " + distanceInMiles);
    }
}
