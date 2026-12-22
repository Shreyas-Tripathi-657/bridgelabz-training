class ProfitAndLossCalculator {
    public static void main(String[] args) {
        int costPrice = 129;
        int sellingPrice = 191;
        double percentageMultiplier = 100.0;

        int profit = sellingPrice - costPrice;
        double profitPercentage = ((double) profit / costPrice) * percentageMultiplier;

        System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " +
                           sellingPrice + "\nThe Profit is INR " + profit +
                           " and the Profit Percentage is " + profitPercentage);
    }
}
