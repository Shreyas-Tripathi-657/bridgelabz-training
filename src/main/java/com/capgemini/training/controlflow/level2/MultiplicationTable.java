package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Prints the multiplication table of a given number from 6 to 9.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class MultiplicationTable {
    private static final int TABLE_START = 6;
    private static final int TABLE_END = 9;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            for (int multiplier = TABLE_START; multiplier <= TABLE_END; multiplier++) {
                System.out.println(number + " * " + multiplier + " = " + (number * multiplier));
            }
        }
    }
}
