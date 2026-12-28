package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Computes total income by adding salary and bonus entered by the user.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class TotalIncomeCalculator {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter salary (INR): ");
            double salary = input.nextDouble();
            System.out.print("Enter bonus (INR): ");
            double bonus = input.nextDouble();

            if (salary < 0.0 || bonus < 0.0) {
                System.out.println("Salary and bonus must be non-negative.");
                return;
            }

            double totalIncome = salary + bonus;
            System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus
                    + ". Hence Total Income is INR " + totalIncome);
        }
    }
}
