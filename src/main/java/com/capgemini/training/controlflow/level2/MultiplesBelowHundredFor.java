package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds all multiples of a positive integer below 100 using a backward for loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class MultiplesBelowHundredFor {
    private static final int UPPER_LIMIT = 100;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer less than 100: ");
            int number = input.nextInt();

            if (number <= 0 || number >= UPPER_LIMIT) {
                System.out.println("Please enter a positive integer strictly less than 100.");
                return;
            }

            System.out.println("Multiples of " + number + " below 100:");
            // Start at UPPER_LIMIT - 1 so multiples are strictly below 100, and test candidate % number == 0
            // (correcting the reversed divisibility wording in the lab sheet hint).
            for (int candidate = UPPER_LIMIT - 1; candidate >= 1; candidate--) {
                if (candidate % number != 0) {
                    continue;
                }
                System.out.println(candidate);
            }
        }
    }
}
