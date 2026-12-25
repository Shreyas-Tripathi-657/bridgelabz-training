package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a positive integer is an Abundant number (sum of proper divisors exceeds the number).
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class AbundantNumberChecker {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("Not an Abundant Number");
                return;
            }

            int divisorSum = 0;
            for (int divisor = 1; divisor < number; divisor++) {
                if (number % divisor == 0) {
                    divisorSum += divisor;
                }
            }

            if (divisorSum > number) {
                System.out.println("Abundant Number");
            } else {
                System.out.println("Not an Abundant Number");
            }
        }
    }
}
