package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Prints whether each integer from 1 to a user-provided natural number is odd or even.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class OddEvenNumbers {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a natural number: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("The number " + number + " is not a natural number.");
                return;
            }

            for (int current = 1; current <= number; current++) {
                if (current % 2 == 0) {
                    System.out.println(current + " is even");
                } else {
                    System.out.println(current + " is odd");
                }
            }
        }
    }
}
