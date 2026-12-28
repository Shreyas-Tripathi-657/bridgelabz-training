package com.capgemini.training.programmingelement;

/**
 * Computes total distance and travel time from Chennai to Bangalore via Vellore.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class TravelComputation {
    private static final int MINUTES_PER_HOUR = 60;

    public static void main(String[] args) {
        String name = "Eric";
        String fromCity = "Chennai";
        String viaCity = "Vellore";
        String toCity = "Bangalore";

        double distanceFromToVia = 156.6;
        int timeFromToVia = 4 * MINUTES_PER_HOUR + 4;
        double distanceViaToFinalCity = 211.8;
        int timeViaToFinalCity = 4 * MINUTES_PER_HOUR + 25;

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from "
                + fromCity + " to " + toCity + " via " + viaCity
                + " is " + totalDistance + " km and the Total Time taken is "
                + totalTime + " minutes");
    }
}
