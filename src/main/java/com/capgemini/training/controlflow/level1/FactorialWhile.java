package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Calculates the factorial of a positive integer using a while loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class FactorialWhile {
    private static final int MAX_SAFE_LONG_FACTORIAL = 20;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }
            // Values above 20! overflow signed 64-bit long.
            if (number > MAX_SAFE_LONG_FACTORIAL) {
                System.out.println("Input exceeds maximum supported value (" + MAX_SAFE_LONG_FACTORIAL + ") for long.");
                return;
            }

            long factorial = 1L;
            int current = 1;
            while (current <= number) {
                factorial *= current;
                current++;
            }

            System.out.println("Factorial of " + number + " = " + factorial);
        }
    }
}
