package com.capgemini.training.programmingelement;

/**
 * Calculates Sam's average percentage mark across Physics, Chemistry, and Maths.
 *
 * @author Shreyas Tripathi
 * @since 22-12-2026
 */
public class AveragePcmMarks {
    private static final int MAX_MARKS_PER_SUBJECT = 100;
    private static final int SUBJECT_COUNT = 3;
    private static final double PERCENTAGE_MULTIPLIER = 100.0;

    public static void main(String[] args) {
        String name = "Sam";
        int mathsMark = 94;
        int physicsMark = 95;
        int chemistryMark = 96;

        int totalMarks = mathsMark + physicsMark + chemistryMark;
        int totalMaxMarks = SUBJECT_COUNT * MAX_MARKS_PER_SUBJECT;
        double averagePercentMark = ((double) totalMarks / totalMaxMarks) * PERCENTAGE_MULTIPLIER;

        System.out.println(name + "'s average mark in PCM is " + averagePercentMark);
    }
}
