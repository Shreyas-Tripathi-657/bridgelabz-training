package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds all multiples of a positive integer below 100 using a backward while loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class MultiplesBelowHundredWhile {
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
            // Start at UPPER_LIMIT - 1 (rather than number - 1 from the lab typo) to list all multiples below 100.
            int counter = UPPER_LIMIT - 1;
            while (counter >= 1) {
                if (counter % number != 0) {
                    counter--;
                    continue;
                }
                System.out.println(counter);
                counter--;
            }
        }
    }
}
