package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Computes the average percentage mark, grade, and remarks for Physics, Chemistry, and Maths.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class StudentGradeCalculator {
    private static final int SUBJECT_COUNT = 3;
    private static final double MIN_MARK = 0.0;
    private static final double MAX_MARK = 100.0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter Physics marks (0-100): ");
            double physics = input.nextDouble();
            System.out.print("Enter Chemistry marks (0-100): ");
            double chemistry = input.nextDouble();
            System.out.print("Enter Maths marks (0-100): ");
            double maths = input.nextDouble();

            if (!isValidMark(physics) || !isValidMark(chemistry) || !isValidMark(maths)) {
                System.out.println("All marks must be between 0 and 100.");
                return;
            }

            double percentage = (physics + chemistry + maths) / SUBJECT_COUNT;
            String grade;
            String remarks;

            // Thresholds use >= on continuous doubles so fractional scores like 79.5 are handled without gaps.
            if (percentage >= 80.0) {
                grade = "A";
                remarks = "(Level 4, above agency-normalized standards)";
            } else if (percentage >= 70.0) {
                grade = "B";
                remarks = "(Level 3, at agency-normalized standards)";
            } else if (percentage >= 60.0) {
                grade = "C";
                remarks = "(Level 2, below, but approaching agency-normalized standards)";
            } else if (percentage >= 50.0) {
                grade = "D";
                remarks = "(Level 1, well below agency-normalized standards)";
            } else if (percentage >= 40.0) {
                grade = "E";
                remarks = "(Level 1-, too below agency-normalized standards)";
            } else {
                grade = "R";
                remarks = "(Remedial standards)";
            }

            System.out.printf("Average Mark: %.2f%%%n", percentage);
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
        }
    }

    private static boolean isValidMark(double mark) {
        return mark >= MIN_MARK && mark <= MAX_MARK;
    }
}
