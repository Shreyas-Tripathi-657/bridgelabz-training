package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Calculates a number raised to an integer power using a for loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class PowerCalculatorFor {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter base number (positive integer): ");
            int number = input.nextInt();
            System.out.print("Enter exponent (non-negative integer): ");
            int power = input.nextInt();

            // Allow power == 0 so x^0 cleanly evaluates to 1.
            if (number <= 0 || power < 0) {
                System.out.println("Base must be positive and exponent must be non-negative.");
                return;
            }

            long result = 1L;
            for (int step = 1; step <= power; step++) {
                result *= number;
            }

            System.out.println(number + "^" + power + " = " + result);
        }
    }
}
