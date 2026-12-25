package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether a given integer is divisible by 5.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class DivisibleByFive {
    private static final int DIVISOR = 5;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            boolean isDivisible = number % DIVISOR == 0;
            System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);
        }
    }
}
