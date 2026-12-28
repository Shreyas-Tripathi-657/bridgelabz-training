package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the university course fee discount and final payable fee from user input.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class UserFeeDiscountCalculator {
    private static final double PERCENTAGE_BASE = 100.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter student fee (INR): ");
            double fee = input.nextDouble();
            System.out.print("Enter university discount percentage: ");
            double discountPercent = input.nextDouble();

            if (fee < 0.0 || discountPercent < 0.0 || discountPercent > PERCENTAGE_BASE) {
                System.out.println("Fee must be non-negative and discount percentage must be between 0 and 100.");
                return;
            }

            double discount = (fee * discountPercent) / PERCENTAGE_BASE;
            double finalFee = fee - discount;

            System.out.println("The discount amount is INR " + discount
                    + " and final discounted fee is INR " + finalFee);
        }
    }
}
