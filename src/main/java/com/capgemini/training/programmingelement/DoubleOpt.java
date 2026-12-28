package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Evaluates four double-precision arithmetic expressions to demonstrate operator precedence.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class DoubleOpt {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter double value for a: ");
            double a = input.nextDouble();
            System.out.print("Enter double value for b: ");
            double b = input.nextDouble();
            System.out.print("Enter double value for c: ");
            double c = input.nextDouble();

            if (b == 0.0) {
                System.out.println("Value of b cannot be zero for division and modulus.");
                return;
            }

            double result1 = a + b * c;
            double result2 = a * b + c;
            double result3 = c + a / b;
            double result4 = a % b + c;

            System.out.println("The results of Double Operations are " + result1 + ", " + result2
                    + ", " + result3 + ", and " + result4);
        }
    }
}
