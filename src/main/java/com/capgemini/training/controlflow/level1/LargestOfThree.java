package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether each of three numbers is the largest among them.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class LargestOfThree {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter three numbers: ");
            double firstNumber = input.nextDouble();
            double secondNumber = input.nextDouble();
            double thirdNumber = input.nextDouble();

            // Use >= so tied maximum values each report as largest.
            boolean isFirstLargest = firstNumber >= secondNumber && firstNumber >= thirdNumber;
            boolean isSecondLargest = secondNumber >= firstNumber && secondNumber >= thirdNumber;
            boolean isThirdLargest = thirdNumber >= firstNumber && thirdNumber >= secondNumber;

            System.out.println("Is the first number the largest? " + isFirstLargest);
            System.out.println("Is the second number the largest? " + isSecondLargest);
            System.out.println("Is the third number the largest? " + isThirdLargest);
        }
    }
}
