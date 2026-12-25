package com.capgemini.training.controlflow.level3;

/**
 * Computes the day of the week (0 = Sunday through 6 = Saturday) for a Gregorian date
 * passed as command-line arguments: month, day, and year.
 *
 * @author Shreyas Tripathi
 * @since 25-12-2026
 */
public class DayOfWeek {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java com.capgemini.training.controlflow.level3.DayOfWeek <month> <day> <year>");
            return;
        }

        int month;
        int day;
        int year;
        try {
            month = Integer.parseInt(args[0]);
            day = Integer.parseInt(args[1]);
            year = Integer.parseInt(args[2]);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid input: month, day, and year must be integers.");
            return;
        }

        if (!isValidDate(month, day, year)) {
            System.out.println("Invalid calendar date.");
            return;
        }

        int dayOfWeek = computeDayOfWeek(month, day, year);
        String dayName = getDayName(dayOfWeek);
        System.out.println(dayOfWeek + " (" + dayName + ")");
    }

    private static int computeDayOfWeek(int month, int day, int year) {
        int y0 = year - (14 - month) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        int d0 = (day + x + (31 * m0) / 12) % 7;
        // Normalize negative remainders for very early dates.
        return (d0 + 7) % 7;
    }

    private static boolean isValidDate(int month, int day, int year) {
        if (month < 1 || month > 12 || day < 1) {
            return false;
        }
        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        int maxDays = switch (month) {
            case 2 -> isLeapYear ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
        return day <= maxDays;
    }

    private static String getDayName(int dayOfWeek) {
        return switch (dayOfWeek) {
            case 0 -> "Sunday";
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            default -> "Unknown";
        };
    }
}
