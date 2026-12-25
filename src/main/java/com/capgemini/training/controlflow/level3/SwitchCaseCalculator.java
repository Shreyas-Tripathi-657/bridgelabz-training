package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Performs basic arithmetic operations (+, -, *, /) using a switch statement.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class SwitchCaseCalculator {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first operand: ");
            double first = input.nextDouble();
            System.out.print("Enter second operand: ");
            double second = input.nextDouble();
            System.out.print("Enter operator (+, -, *, /): ");
            String operator = input.next();

            switch (operator) {
                case "+" -> System.out.println("Result: " + (first + second));
                case "-" -> System.out.println("Result: " + (first - second));
                case "*" -> System.out.println("Result: " + (first * second));
                case "/" -> {
                    if (second == 0.0) {
                        System.out.println("Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + (first / second));
                    }
                }
                default -> System.out.println("Invalid Operator");
            }
        }
    }
}
