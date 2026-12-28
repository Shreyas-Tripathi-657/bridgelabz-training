package com.capgemini.training.programmingelement;

/**
 * Computes equal pens per student and remaining pens when dividing 14 pens among 3 students.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class PenDistribution {
    private static final int TOTAL_PENS = 14;
    private static final int TOTAL_STUDENTS = 3;

    public static void main(String[] args) {
        int pensPerStudent = TOTAL_PENS / TOTAL_STUDENTS;
        int remainingPens = TOTAL_PENS % TOTAL_STUDENTS;

        System.out.println("The Pen Per Student is " + pensPerStudent
                + " and the remaining pen not distributed is " + remainingPens);
    }
}
