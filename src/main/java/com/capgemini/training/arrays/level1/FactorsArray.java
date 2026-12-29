package com.capgemini.training.arrays.level1;// Program to find all factors of a positive integer and store them in a dynamically resized array
import java.util.Scanner;

class FactorsArray {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables
        int minValidNumber = 1;
        int remainderZero = 0;
        int maxFactor = 10;
        int growthFactor = 2;

        // Take user input for a positive integer
        System.out.print("Enter a positive integer to find its factors: ");

        // Validate that the entered value is an integer
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }

        int number = input.nextInt();

        // Validate that the number is positive
        if (number < minValidNumber) {
            System.err.println("Invalid Number. Please enter a positive integer (>= 1).");
            input.close();
            System.exit(0);
        }

        // Initialize the factors array and index counter
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find all factors from 1 to the entered number
        for (int i = minValidNumber; i <= number; i++) {
            if (number % i == remainderZero) {
                // Resize the array to double its current capacity when full
                if (index == maxFactor) {
                    maxFactor *= growthFactor;
                    int[] temp = new int[maxFactor];

                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }

                    factors = temp;
                }

                // Store the factor and increment the index counter
                factors[index] = i;
                index++;
            }
        }

        // Display all factors stored in the array
        System.out.print("\nFactors of " + number + ": ");
        for (int i = 0; i < factors.length && i < index; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();

        // Close the Scanner Object
        input.close();
    }
}
