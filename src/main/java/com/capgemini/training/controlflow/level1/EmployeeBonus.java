package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Calculates a 5% employee bonus when years of service exceed 5 years.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class EmployeeBonus {
    private static final double BONUS_RATE = 0.05;
    private static final double MIN_SERVICE_YEARS = 5.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter salary: ");
            double salary = input.nextDouble();
            System.out.print("Enter years of service: ");
            double yearsOfService = input.nextDouble();

            if (salary < 0.0 || yearsOfService < 0.0) {
                System.out.println("Salary and years of service must be non-negative.");
                return;
            }

            double bonusAmount = yearsOfService > MIN_SERVICE_YEARS ? salary * BONUS_RATE : 0.0;
            System.out.printf("Bonus amount: %.2f%n", bonusAmount);
        }
    }
}
