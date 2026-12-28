package com.capgemini.training.programmingelement;

/**
 * Displays Sam's roll number, percentage marks, and pass/fail result.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class DisplayResult {
    public static void main(String[] args) {
        String name = "Sam";
        int rollNumber = 1;
        double percentMarks = 99.99;
        char result = 'P';

        System.out.println("Displaying Result:\n" + name + " with Roll Number "
                + rollNumber + " has Scored " + percentMarks + "% Marks and Result is " + result);
    }
}
