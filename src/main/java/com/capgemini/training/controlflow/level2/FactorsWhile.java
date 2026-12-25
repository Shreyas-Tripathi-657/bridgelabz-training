package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds and prints all proper factors of a positive integer using a while loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class FactorsWhile {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }
            if (number == 1) {
                System.out.println("1 has no factors less than itself.");
                return;
            }

            System.out.println("Factors of " + number + " (excluding itself):");
            int counter = 1;
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        }
    }
}
