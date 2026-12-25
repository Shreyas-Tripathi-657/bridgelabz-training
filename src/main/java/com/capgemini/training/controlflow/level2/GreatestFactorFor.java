package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the greatest factor of a number besides itself using a for loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class GreatestFactorFor {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }
            if (number == 1) {
                System.out.println("1 has no factor other than itself.");
                return;
            }

            int greatestFactor = 1;
            for (int candidate = number - 1; candidate >= 1; candidate--) {
                if (number % candidate == 0) {
                    greatestFactor = candidate;
                    break;
                }
            }

            System.out.println("Greatest factor of " + number + " besides itself: " + greatestFactor);
        }
    }
}
