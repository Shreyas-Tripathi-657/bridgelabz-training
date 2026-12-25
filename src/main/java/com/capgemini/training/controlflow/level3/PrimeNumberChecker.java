package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Determines whether a given integer is a prime number.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class PrimeNumberChecker {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int number = input.nextInt();

            boolean isPrime = number > 1;
            // Stop strictly before number because every integer is divisible by itself.
            for (int divisor = 2; isPrime && divisor < number; divisor++) {
                if (number % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(number + " is a Prime Number.");
            } else {
                System.out.println(number + " is not a Prime Number.");
            }
        }
    }
}
