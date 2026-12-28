package com.capgemini.training.programmingelement;

/**
 * Calculates profit and profit percentage for fixed cost and selling prices.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class ProfitAndLossCalculator {
    private static final double PERCENTAGE_MULTIPLIER = 100.0;

    public static void main(String[] args) {
        int costPrice = 129;
        int sellingPrice = 191;

        int profit = sellingPrice - costPrice;
        double profitPercentage = ((double) profit / costPrice) * PERCENTAGE_MULTIPLIER;

        System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR "
                + sellingPrice + "\nThe Profit is INR " + profit
                + " and the Profit Percentage is " + profitPercentage);
    }
}
