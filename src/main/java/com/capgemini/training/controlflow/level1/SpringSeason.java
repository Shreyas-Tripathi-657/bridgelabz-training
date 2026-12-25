package com.capgemini.training.controlflow.level1;

/**
 * Checks whether a date passed via command-line arguments falls in Spring Season (March 20 to June 20).
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class SpringSeason {
    private static final int MARCH = 3;
    private static final int APRIL = 4;
    private static final int MAY = 5;
    private static final int JUNE = 6;
    private static final int SPRING_START_DAY = 20;
    private static final int SPRING_END_DAY = 20;

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java com.capgemini.training.controlflow.level1.SpringSeason <month> <day>");
            return;
        }

        int month;
        int day;
        try {
            month = Integer.parseInt(args[0]);
            day = Integer.parseInt(args[1]);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid input: month and day must be integers.");
            return;
        }

        if (!isValidDate(month, day)) {
            System.out.println("Invalid calendar date.");
            return;
        }

        if (isSpringSeason(month, day)) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }

    private static boolean isValidDate(int month, int day) {
        if (month < 1 || month > 12 || day < 1) {
            return false;
        }
        // Allow up to 29 days in February because no year is provided.
        int maxDays = switch (month) {
            case 2 -> 29;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
        return day <= maxDays;
    }

    private static boolean isSpringSeason(int month, int day) {
        return (month == MARCH && day >= SPRING_START_DAY)
                || month == APRIL
                || month == MAY
                || (month == JUNE && day <= SPRING_END_DAY);
    }
}
