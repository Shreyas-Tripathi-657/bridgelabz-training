package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Computes total travel distance (in miles) and travel time (in minutes) from user input.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class TravelComputationInput {
    private static final int MINUTES_PER_HOUR = 60;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter traveler name: ");
            String name = input.nextLine();
            System.out.print("Enter starting city: ");
            String fromCity = input.nextLine();
            System.out.print("Enter via city: ");
            String viaCity = input.nextLine();
            System.out.print("Enter destination city: ");
            String toCity = input.nextLine();

            System.out.print("Enter distance from " + fromCity + " to " + viaCity + " (in miles): ");
            double distanceFromToVia = input.nextDouble();
            System.out.print("Enter distance from " + viaCity + " to " + toCity + " (in miles): ");
            double distanceViaToFinalCity = input.nextDouble();

            System.out.print("Enter travel hours from " + fromCity + " to " + viaCity + ": ");
            int hoursFromToVia = input.nextInt();
            System.out.print("Enter remaining travel minutes from " + fromCity + " to " + viaCity + ": ");
            int minsFromToVia = input.nextInt();

            System.out.print("Enter travel hours from " + viaCity + " to " + toCity + ": ");
            int hoursViaToFinalCity = input.nextInt();
            System.out.print("Enter remaining travel minutes from " + viaCity + " to " + toCity + ": ");
            int minsViaToFinalCity = input.nextInt();

            if (distanceFromToVia < 0.0 || distanceViaToFinalCity < 0.0
                    || hoursFromToVia < 0 || minsFromToVia < 0
                    || hoursViaToFinalCity < 0 || minsViaToFinalCity < 0) {
                System.out.println("Distances and travel durations must be non-negative.");
                return;
            }

            int timeFromToVia = hoursFromToVia * MINUTES_PER_HOUR + minsFromToVia;
            int timeViaToFinalCity = hoursViaToFinalCity * MINUTES_PER_HOUR + minsViaToFinalCity;
            double totalDistance = distanceFromToVia + distanceViaToFinalCity;
            int totalTime = timeFromToVia + timeViaToFinalCity;

            System.out.println("The Total Distance travelled by " + name + " from "
                    + fromCity + " to " + toCity + " via " + viaCity
                    + " is " + totalDistance + " miles and the Total Time taken is "
                    + totalTime + " minutes");
        }
    }
}
