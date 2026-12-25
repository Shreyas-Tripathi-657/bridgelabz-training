package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Prints FizzBuzz output from 1 up to a positive integer using a while loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class FizzBuzzWhile {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }

            int current = 1;
            while (current <= number) {
                if (current % 3 == 0 && current % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (current % 3 == 0) {
                    System.out.println("Fizz");
                } else if (current % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(current);
                }
                current++;
            }
        }
    }
}
