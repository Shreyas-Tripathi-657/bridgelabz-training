package com.capgemini.training.programmingelement;

/**
 * Calculates Harry's age in 2024 given a birth year of 2000.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class HarryAgeCalculator {
    private static final int BIRTH_YEAR = 2000;
    private static final int CURRENT_YEAR = 2024;

    public static void main(String[] args) {
        String name = "Harry";
        int age = CURRENT_YEAR - BIRTH_YEAR;

        System.out.println(name + "'s age in " + CURRENT_YEAR + " is " + age);
    }
}
