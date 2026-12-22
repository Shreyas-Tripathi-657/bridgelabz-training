import java.util.Scanner;

class PoundsToKilogramsConverter {
    public static void main(String[] args) {
        double poundToKgFactor = 2.2;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();

        double weightInKg = weightInPounds * poundToKgFactor;

        System.out.println("The weight of the person in pound is " + weightInPounds +
                           " and in kg is " + weightInKg);

        input.close();
    }
}
