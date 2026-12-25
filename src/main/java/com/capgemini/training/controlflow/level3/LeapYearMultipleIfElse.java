package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a Gregorian calendar year is a leap year using both multiple if-else branches
 * and a single logical condition.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class LeapYearMultipleIfElse {
    private static final int GREGORIAN_START_YEAR = 1582;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a year (>= 1582): ");
            int year = input.nextInt();

            // Gregorian leap year rules apply starting from 1582.
            if (year < GREGORIAN_START_YEAR) {
                System.out.println("The LeapYear program only works for year >= 1582.");
                return;
            }

            boolean isLeapMultipleIf = checkWithMultipleIfElse(year);
            boolean isLeapSingleIf = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

            System.out.println("Part 1 (multiple if-else): " + formatLeapYearResult(year, isLeapMultipleIf));
            System.out.println("Part 2 (single if): " + formatLeapYearResult(year, isLeapSingleIf));
        }
    }

    private static boolean checkWithMultipleIfElse(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return true;
        } else {
            return false;
        }
    }

    private static String formatLeapYearResult(int year, boolean isLeapYear) {
        return isLeapYear ? year + " is a Leap Year" : year + " is not a Leap Year";
    }
}
