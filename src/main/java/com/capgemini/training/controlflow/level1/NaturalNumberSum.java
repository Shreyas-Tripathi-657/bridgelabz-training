package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether a number is a natural number and computes the sum using the formula.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class NaturalNumberSum {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            if (number > 0) {
                long sum = (long) number * (number + 1) / 2;
                System.out.println("The sum of " + number + " natural numbers is " + sum);
            } else {
                System.out.println("The number " + number + " is not a natural number");
            }
        }
    }
}
