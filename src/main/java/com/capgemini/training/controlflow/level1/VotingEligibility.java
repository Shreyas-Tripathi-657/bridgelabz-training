package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether a person is eligible to vote based on age.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class VotingEligibility {
    private static final int MIN_VOTING_AGE = 18;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter age: ");
            int age = input.nextInt();

            if (age < 0) {
                System.out.println("Invalid age: age cannot be negative.");
            } else if (age >= MIN_VOTING_AGE) {
                System.out.println("The person's age is " + age + " and can vote.");
            } else {
                System.out.println("The person's age is " + age + " and cannot vote.");
            }
        }
    }
}
