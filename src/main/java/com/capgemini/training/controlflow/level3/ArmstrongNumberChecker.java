package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether an integer is an Armstrong number using the sum of cubes of its digits.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class ArmstrongNumberChecker {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int number = input.nextInt();

            if (number < 0) {
                System.out.println(number + " is not an Armstrong Number.");
                return;
            }

            // Follows the lab specification comparing sum of digit cubes (e.g. 153 = 1^3 + 5^3 + 3^3).
            int originalNumber = number;
            int sum = 0;

            while (originalNumber != 0) {
                int digit = originalNumber % 10;
                sum += digit * digit * digit;
                originalNumber /= 10;
            }

            if (sum == number) {
                System.out.println(number + " is an Armstrong Number.");
            } else {
                System.out.println(number + " is not an Armstrong Number.");
            }
        }
    }
}
