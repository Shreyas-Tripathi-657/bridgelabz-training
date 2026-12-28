package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Evaluates four integer arithmetic expressions to demonstrate operator precedence.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class IntOperation {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter integer value for a: ");
            int a = input.nextInt();
            System.out.print("Enter integer value for b: ");
            int b = input.nextInt();
            System.out.print("Enter integer value for c: ");
            int c = input.nextInt();

            if (b == 0) {
                System.out.println("Value of b cannot be zero for division and modulus.");
                return;
            }

            int result1 = a + b * c;
            int result2 = a * b + c;
            int result3 = c + a / b;
            int result4 = a % b + c;

            System.out.println("The results of Int Operations are " + result1 + ", " + result2
                    + ", " + result3 + ", and " + result4);
        }
    }
}
