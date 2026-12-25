package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Counts the number of digits in an integer entered by the user.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class DigitCounter {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int number = input.nextInt();

            int count = 0;
            int remainingNumber = number;

            // Zero has one digit even though the division loop executes zero times for it.
            if (remainingNumber == 0) {
                count = 1;
            } else {
                while (remainingNumber != 0) {
                    remainingNumber /= 10;
                    count++;
                }
            }

            System.out.println("Number of digits in " + number + " = " + count);
        }
    }
}
