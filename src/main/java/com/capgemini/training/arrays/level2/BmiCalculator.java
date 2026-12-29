package com.capgemini.training.arrays.level2;// Program to calculate BMI and weight status for multiple persons using 1D arrays
import java.util.Scanner;

class BmiCalculator {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables for validation and BMI classification thresholds
        int minPersons = 1;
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

        // Create arrays to store weight (kg), height (m), BMI, and weight status
        double[] weights = new double[numberOfPersons];
        double[] heights = new double[numberOfPersons];
        double[] bmis = new double[numberOfPersons];
        String[] weightStatuses = new String[numberOfPersons];

        // Take user input for weight and height of each person
        System.out.println("\nEnter weight (in kg) and height (in meters) for each person:");
        for (int i = 0; i < weights.length; i++) {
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

            // Store validated inputs
            weights[i] = weight;
            heights[i] = height;
        }

        // Calculate BMI and determine weight status for each person
        for (int i = 0; i < bmis.length; i++) {
            double currentBmi = weights[i] / (heights[i] * heights[i]);
            bmis[i] = currentBmi;

            if (currentBmi < underweightLimit) {
                weightStatuses[i] = "Underweight";
            } else if (currentBmi < normalLimit) {
                weightStatuses[i] = "Normal";
            } else if (currentBmi < overweightLimit) {
                weightStatuses[i] = "Overweight";
            } else {
                weightStatuses[i] = "Obese";
            }
        }

        // Display height, weight, BMI, and weight status of each person
        System.out.println("\nBMI Report:");
        for (int i = 0; i < bmis.length; i++) {
            System.out.printf(
                "Person %d -> Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                (i + 1), heights[i], weights[i], bmis[i], weightStatuses[i]
            );
        }

        // Close the Scanner Object
        input.close();
    }
}
