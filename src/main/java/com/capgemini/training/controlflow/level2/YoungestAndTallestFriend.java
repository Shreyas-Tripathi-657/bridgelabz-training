package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter Amar's age and height: ");
            int amarAge = input.nextInt();
            double amarHeight = input.nextDouble();

            System.out.print("Enter Akbar's age and height: ");
            int akbarAge = input.nextInt();
            double akbarHeight = input.nextDouble();

            System.out.print("Enter Anthony's age and height: ");
            int anthonyAge = input.nextInt();
            double anthonyHeight = input.nextDouble();

            if (amarAge < 0 || akbarAge < 0 || anthonyAge < 0
                    || amarHeight <= 0.0 || akbarHeight <= 0.0 || anthonyHeight <= 0.0) {
                System.out.println("Ages must be non-negative and heights must be positive.");
                return;
            }

            int minAge = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
            double maxHeight = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));

            String youngest = buildMatchingNames(
                    amarAge == minAge,
                    akbarAge == minAge,
                    anthonyAge == minAge
            );
            String tallest = buildMatchingNames(
                    amarHeight == maxHeight,
                    akbarHeight == maxHeight,
                    anthonyHeight == maxHeight
            );

            System.out.println("Youngest friend(s) (age " + minAge + "): " + youngest);
            System.out.println("Tallest friend(s) (height " + maxHeight + "): " + tallest);
        }
    }

    private static String buildMatchingNames(boolean includeAmar, boolean includeAkbar, boolean includeAnthony) {
        String result = "";
        if (includeAmar) {
            result = "Amar";
        }
        if (includeAkbar) {
            result = result.isEmpty() ? "Akbar" : result + ", Akbar";
        }
        if (includeAnthony) {
            result = result.isEmpty() ? "Anthony" : result + ", Anthony";
        }
        return result;
    }
}
