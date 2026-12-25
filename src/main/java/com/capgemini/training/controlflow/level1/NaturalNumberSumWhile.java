package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Computes the sum of n natural numbers using a while loop and compares it with the formula.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class NaturalNumberSumWhile {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a natural number: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("The number " + number + " is not a natural number.");
                return;
            }

            long formulaSum = (long) number * (number + 1) / 2;
            long loopSum = 0;
            int current = 1;

            while (current <= number) {
                loopSum += current;
                current++;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + loopSum);
            System.out.println("Both computations match: " + (formulaSum == loopSum));
        }
    }
}
