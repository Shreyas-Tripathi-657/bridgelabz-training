package com.capgemini.training.controlflow.samples;

import java.util.Scanner;

/**
 * Checks whether three given angles form the internal angles of a triangle.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class TriangleChecker {
    private static final int TRIANGLE_ANGLE_SUM = 180;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter three angles: ");
            int angleX = input.nextInt();
            int angleY = input.nextInt();
            int angleZ = input.nextInt();

            int sumOfAngles = angleX + angleY + angleZ;
            System.out.println("The given angles " + angleX + ", " + angleY + ", " + angleZ
                    + " add to " + sumOfAngles);

            // Internal angles of a valid Euclidean triangle must each be strictly positive.
            if (angleX > 0 && angleY > 0 && angleZ > 0 && sumOfAngles == TRIANGLE_ANGLE_SUM) {
                System.out.println("The given angles are internal angles of a triangle.");
            } else {
                System.out.println("The given angles are not internal angles of a triangle.");
            }
        }
    }
}
