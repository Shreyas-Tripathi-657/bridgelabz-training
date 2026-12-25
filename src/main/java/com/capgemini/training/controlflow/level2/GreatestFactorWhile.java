package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the greatest factor of a number besides itself using a while loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class GreatestFactorWhile {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }
            if (number == 1) {
                System.out.println("1 has no factor other than itself.");
                return;
            }

            int greatestFactor = 1;
            int counter = number - 1;
            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }

            System.out.println("Greatest factor of " + number + " besides itself: " + greatestFactor);
        }
    }
}
