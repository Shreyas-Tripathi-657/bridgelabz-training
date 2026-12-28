package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Divides a given number of chocolates equally among children and reports the remainder.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class ChocolateDistribution {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter total number of chocolates: ");
            int numberOfChocolates = input.nextInt();
            System.out.print("Enter total number of children: ");
            int numberOfChildren = input.nextInt();

            if (numberOfChocolates < 0 || numberOfChildren <= 0) {
                System.out.println("Chocolates must be non-negative and children must be positive.");
                return;
            }

            int chocolatesPerChild = numberOfChocolates / numberOfChildren;
            int remainingChocolates = numberOfChocolates % numberOfChildren;

            System.out.println("The number of chocolates each child gets is " + chocolatesPerChild
                    + " and the number of remaining chocolates are " + remainingChocolates);
        }
    }
}
