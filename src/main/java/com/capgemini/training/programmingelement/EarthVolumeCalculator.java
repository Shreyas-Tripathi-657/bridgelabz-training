package com.capgemini.training.programmingelement;

/**
 * Computes the volume of Earth in cubic kilometers and cubic miles.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class EarthVolumeCalculator {
    private static final double EARTH_RADIUS_KM = 6378.0;
    private static final double SPHERE_FACTOR_NUMERATOR = 4.0;
    private static final double SPHERE_FACTOR_DENOMINATOR = 3.0;
    // Matches the 1 mile = 1.6 km approximation used in the paired Level 1 converter exercise.
    private static final double KM_PER_MILE = 1.6;

    public static void main(String[] args) {
        double volumeFactor = (SPHERE_FACTOR_NUMERATOR / SPHERE_FACTOR_DENOMINATOR) * Math.PI;
        double radiusInMiles = EARTH_RADIUS_KM / KM_PER_MILE;

        double volumeInKm3 = volumeFactor * EARTH_RADIUS_KM * EARTH_RADIUS_KM * EARTH_RADIUS_KM;
        double volumeInMiles3 = volumeFactor * radiusInMiles * radiusInMiles * radiusInMiles;

        System.out.println("The volume of earth in cubic kilometers is " + volumeInKm3
                + " and cubic miles is " + volumeInMiles3);
    }
}
