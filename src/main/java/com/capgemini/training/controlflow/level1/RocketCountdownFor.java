package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Counts down from a user-supplied value to 1 using a for loop.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class RocketCountdownFor {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter countdown start value: ");
            int startValue = input.nextInt();

            if (startValue < 1) {
                System.out.println("Please enter an integer greater than or equal to 1.");
                return;
            }

            for (int counter = startValue; counter >= 1; counter--) {
                System.out.println(counter);
            }
        }
    }
}
