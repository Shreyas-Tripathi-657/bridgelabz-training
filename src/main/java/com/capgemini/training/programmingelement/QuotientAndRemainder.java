package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Computes the quotient and remainder of two integers entered by the user.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class QuotientAndRemainder {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first number: ");
            int number1 = input.nextInt();
            System.out.print("Enter second number: ");
            int number2 = input.nextInt();

            if (number2 == 0) {
                System.out.println("Cannot divide by zero.");
                return;
            }

            int quotient = number1 / number2;
            int remainder = number1 % number2;

            System.out.println("The Quotient is " + quotient + " and Reminder is " + remainder
                    + " of two number " + number1 + " and " + number2);
        }
    }
}
