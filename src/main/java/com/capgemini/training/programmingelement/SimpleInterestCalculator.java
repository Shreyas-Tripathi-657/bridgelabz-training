package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates Simple Interest from principal, annual interest rate, and time in years.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class SimpleInterestCalculator {
    private static final double PERCENTAGE_BASE = 100.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter Principal amount: ");
            double principal = input.nextDouble();
            System.out.print("Enter Rate of Interest: ");
            double rate = input.nextDouble();
            System.out.print("Enter Time (in years): ");
            double time = input.nextDouble();

            if (principal < 0.0 || rate < 0.0 || time < 0.0) {
                System.out.println("Principal, rate, and time must be non-negative.");
                return;
            }

            double simpleInterest = (principal * rate * time) / PERCENTAGE_BASE;
            System.out.println("The Simple Interest is " + simpleInterest
                    + " for Principal " + principal + ", Rate of Interest " + rate
                    + " and Time " + time);
        }
    }
}
