package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether the first of three numbers is the smallest.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class SmallestOfThree {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter three numbers: ");
            double firstNumber = input.nextDouble();
            double secondNumber = input.nextDouble();
            double thirdNumber = input.nextDouble();

            // Use <= so tied minimum values still report the first number as smallest.
            boolean isFirstSmallest = firstNumber <= secondNumber && firstNumber <= thirdNumber;
            System.out.println("Is the first number the smallest? " + isFirstSmallest);
        }
    }
}
