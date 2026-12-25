package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Sums floating-point numbers entered by the user until 0 is entered.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class SumUntilZero {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double total = 0.0;
            System.out.print("Enter a number (0 to stop): ");
            double enteredValue = input.nextDouble();

            while (enteredValue != 0.0) {
                total += enteredValue;
                System.out.print("Enter a number (0 to stop): ");
                enteredValue = input.nextDouble();
            }

            System.out.println("Total sum = " + total);
        }
    }
}
