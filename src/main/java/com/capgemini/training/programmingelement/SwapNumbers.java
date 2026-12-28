package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Swaps two integers entered by the user using a temporary variable.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class SwapNumbers {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first number: ");
            int number1 = input.nextInt();
            System.out.print("Enter second number: ");
            int number2 = input.nextInt();

            int temp = number1;
            number1 = number2;
            number2 = temp;

            System.out.println("The swapped numbers are " + number1 + " and " + number2);
        }
    }
}
