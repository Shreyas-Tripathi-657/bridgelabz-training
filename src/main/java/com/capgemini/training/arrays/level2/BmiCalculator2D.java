// Program to calculate BMI and weight status for multiple persons using a 2D array
import java.util.Scanner;

class BmiCalculator2D {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables for validation, column indices, and BMI thresholds
        int minPersons = 1;
        int numberOfAttributes = 3;
        int weightColumn = 0;
        int heightColumn = 1;
        int bmiColumn = 2;
        double minPositiveValue = 0.0;
        double underweightLimit = 18.5;
        double normalLimit = 25.0;
        double overweightLimit = 40.0;

        // Take user input for the number of persons
        System.out.print("Enter the number of persons: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int numberOfPersons = input.nextInt();

        // Validate that the number of persons is positive
        if (numberOfPersons < minPersons) {
            System.err.println("Invalid Number. Number of persons must be at least 1.");
            input.close();
            System.exit(0);
        }

        // Create a 2D array for weight, height, and BMI, and a 1D array for weight status
        double[][] personData = new double[numberOfPersons][numberOfAttributes];
        String[] weightStatus = new String[numberOfPersons];

        // Take user input for weight and height of each person
        System.out.println("\nEnter weight (in kg) and height (in meters) for each person:");
        for (int i = 0; i < personData.length; i++) {
            System.out.println("\nPerson " + (i + 1) + ":");

            // Take and validate weight input
            System.out.print("Enter weight (kg): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid weight input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double weight = input.nextDouble();
            if (weight <= minPositiveValue) {
                System.err.println("Invalid weight. Please enter a positive value.");
                i--;
                continue;
            }

            // Take and validate height input
            System.out.print("Enter height (m): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid height input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double height = input.nextDouble();
            if (height <= minPositiveValue) {
                System.err.println("Invalid height. Please enter a positive value.");
                i--;
                continue;
            }

            // Save validated weight and height into the 2D array
            personData[i][weightColumn] = weight;
            personData[i][heightColumn] = height;
        }

        // Calculate BMI and determine weight status for each person
        for (int i = 0; i < personData.length; i++) {
            double weight = personData[i][weightColumn];
            double height = personData[i][heightColumn];
            double bmi = weight / (height * height);
            personData[i][bmiColumn] = bmi;

            if (bmi < underweightLimit) {
                weightStatus[i] = "Underweight";
            } else if (bmi < normalLimit) {
                weightStatus[i] = "Normal";
            } else if (bmi < overweightLimit) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display height, weight, BMI, and weight status of each person
        System.out.println("\nBMI Report:");
        for (int i = 0; i < personData.length; i++) {
            System.out.printf(
                "Person %d -> Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                (i + 1),
                personData[i][heightColumn],
                personData[i][weightColumn],
                personData[i][bmiColumn],
                weightStatus[i]
            );
        }

        // Close the Scanner Object
        input.close();
    }
}
