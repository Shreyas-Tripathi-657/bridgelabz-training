package com.capgemini.training.controlflow.samples;

import java.util.Scanner;

/**
 * Computes the sum of all digits of an integer entered by the user.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class SumOfDigits {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int originalNumber = input.nextInt();

            // Widen to long before Math.abs to avoid overflow on Integer.MIN_VALUE.
            long remainingNumber = Math.abs((long) originalNumber);
            long digitSum = 0;

            while (remainingNumber != 0) {
                digitSum += remainingNumber % 10;
                remainingNumber /= 10;
            }

            System.out.println("The sum of digits of number " + originalNumber + " = " + digitSum);
        }
    }
}
