package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Determines whether an integer is positive, negative, or zero.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class NumberSignChecker {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            if (number > 0) {
                System.out.println("positive");
            } else if (number < 0) {
                System.out.println("negative");
            } else {
                System.out.println("zero");
            }
        }
    }
}
