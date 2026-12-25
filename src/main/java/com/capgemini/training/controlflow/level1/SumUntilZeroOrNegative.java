package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Sums numbers until the user enters 0 or a negative value using an infinite loop and break.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double total = 0.0;

            while (true) {
                System.out.print("Enter a number (0 or negative to stop): ");
                double enteredValue = input.nextDouble();

                if (enteredValue <= 0.0) {
                    break;
                }
                total += enteredValue;
            }

            System.out.println("Total sum = " + total);
        }
    }
}
