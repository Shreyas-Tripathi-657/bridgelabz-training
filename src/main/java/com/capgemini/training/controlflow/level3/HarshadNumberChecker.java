package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a positive integer is a Harshad number (divisible by the sum of its digits).
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class HarshadNumberChecker {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");
            int number = input.nextInt();

            // Require positive input to prevent division by zero when digit sum is 0.
            if (number <= 0) {
                System.out.println("Not a Harshad Number");
                return;
            }

            int tempNumber = number;
            int digitSum = 0;

            while (tempNumber != 0) {
                digitSum += tempNumber % 10;
                tempNumber /= 10;
            }

            if (number % digitSum == 0) {
                System.out.println("Harshad Number");
            } else {
                System.out.println("Not a Harshad Number");
            }
        }
    }
}
