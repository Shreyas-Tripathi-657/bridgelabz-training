package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Calculates a number raised to an integer power using a while loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class PowerCalculatorWhile {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter base number (positive integer): ");
            int number = input.nextInt();
            System.out.print("Enter exponent (non-negative integer): ");
            int power = input.nextInt();

            if (number <= 0 || power < 0) {
                System.out.println("Base must be positive and exponent must be non-negative.");
                return;
            }

            long result = 1L;
            int counter = 0;
            // Loop while counter < power (the lab hint writes "counter == power" as a typo for the exit condition).
            while (counter < power) {
                result *= number;
                counter++;
            }

            System.out.println(number + "^" + power + " = " + result);
        }
    }
}
