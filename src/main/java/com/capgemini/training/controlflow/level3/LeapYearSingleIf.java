package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a Gregorian calendar year is a leap year using a single if condition
 * with logical AND and OR operators.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class LeapYearSingleIf {
    private static final int GREGORIAN_START_YEAR = 1582;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a year (>= 1582): ");
            int year = input.nextInt();

            if (year < GREGORIAN_START_YEAR) {
                System.out.println("The LeapYear program only works for year >= 1582.");
                return;
            }

            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }
        }
    }
}
