// Program to calculate Simple Interest using a method
import java.util.Scanner;

class SimpleInterest {
    // Method to calculate simple interest from principal, rate, and time
    public double calculateSimpleInterest(double principal, double rate, double time) {
        double hundredDivisor = 100.0;
        double simpleInterest = (principal * rate * time) / hundredDivisor;
        return simpleInterest;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation variables
        double minPositiveValue = 0.0;

        // Take and validate principal input
        System.out.print("Enter Principal amount: ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a valid numeric principal.");
            input.close();
            System.exit(0);
        }
        double principal = input.nextDouble();
        if (principal <= minPositiveValue) {
            System.err.println("Invalid Principal. Principal must be greater than 0.");
            input.close();
            System.exit(0);
        }

        // Take and validate rate of interest input
        System.out.print("Enter Rate of Interest (in %): ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a valid numeric rate.");
            input.close();
            System.exit(0);
        }
        double rate = input.nextDouble();
        if (rate < minPositiveValue) {
            System.err.println("Invalid Rate. Rate of interest cannot be negative.");
            input.close();
            System.exit(0);
        }

        // Take and validate time input
        System.out.print("Enter Time (in years): ");
        if (!input.hasNextDouble()) {
            System.err.println("Invalid Input. Please enter a valid numeric time.");
            input.close();
            System.exit(0);
        }
        double time = input.nextDouble();
        if (time <= minPositiveValue) {
            System.err.println("Invalid Time. Time must be greater than 0.");
            input.close();
            System.exit(0);
        }

        // Create object and compute simple interest
        SimpleInterest calculator = new SimpleInterest();
        double simpleInterest = calculator.calculateSimpleInterest(principal, rate, time);

        // Display the result
        System.out.printf(
            "The Simple Interest is %.2f for Principal %.2f, Rate of Interest %.2f and Time %.2f%n",
            simpleInterest, principal, rate, time
        );

        // Close the Scanner Object
        input.close();
    }
}
