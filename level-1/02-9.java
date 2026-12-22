import java.util.Scanner;

class UserFeeDiscountCalculator {
    public static void main(String[] args) {
        double fee;
        double discountPercent;
        double percentageBase = 100.0;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student fee (INR): ");
        fee = input.nextDouble();

        System.out.print("Enter university discount percentage: ");
        discountPercent = input.nextDouble();

        double discount = (fee * discountPercent) / percentageBase;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount +
                           " and final discounted fee is INR " + finalFee);

        input.close();
    }
}
