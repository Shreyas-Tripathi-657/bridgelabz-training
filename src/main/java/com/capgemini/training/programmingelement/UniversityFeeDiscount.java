package com.capgemini.training.programmingelement;

/**
 * Calculates the discount amount and final payable fee for fixed course fee values.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class UniversityFeeDiscount {
    private static final double PERCENTAGE_BASE = 100.0;

    public static void main(String[] args) {
        double fee = 125000.0;
        double discountPercent = 10.0;

        double discount = (fee * discountPercent) / PERCENTAGE_BASE;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + finalFee);
    }
}
