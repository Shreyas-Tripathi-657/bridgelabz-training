// Program to display the calendar for a given month and year using the Gregorian algorithm
import java.util.Scanner;

class CalendarDisplay {
    // Method to get the name of the month (1-12)
    public String getMonthName(int month) {
        String[] monthNames = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        return monthNames[month - 1];
    }

    // Method to check whether a year is a leap year
    public boolean isLeapYear(int year) {
        int four = 4;
        int hundred = 100;
        int fourHundred = 400;
        int zero = 0;
        return (year % four == zero && year % hundred != zero) || (year % fourHundred == zero);
    }

    // Method to get the number of days in a month for the given year
    public int getDaysInMonth(int month, int year) {
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int february = 2;
        int leapFebDays = 29;

        if (month == february && isLeapYear(year)) {
            return leapFebDays;
        }
        return daysInMonth[month - 1];
    }

    // Method to calculate the day of the week (0=Sun .. 6=Sat) for the 1st day of the month
    public int getFirstDayOfMonth(int month, int year) {
        int firstDay = 1;
        int y0 = year - (14 - month) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        int d0 = (firstDay + x + (31 * m0) / 12) % 7;
        return d0;
    }

    // Method to display the formatted monthly calendar using two loops
    public void displayCalendar(int month, int year) {
        String monthName = getMonthName(month);
        int daysInMonth = getDaysInMonth(month, year);
        int firstDay = getFirstDayOfMonth(month, year);
        int daysPerWeek = 7;

        System.out.println("\n" + monthName + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // First loop: print leading blank spaces before the 1st day
        for (int i = 0; i < firstDay; i++) {
            System.out.print("    ");
        }

        // Second loop: print each day right-justified with newline after Saturday
        for (int day = 1; day <= daysInMonth; day++) {
            System.out.printf("%3d ", day);
            if ((day + firstDay) % daysPerWeek == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed validation limits
        int minMonth = 1;
        int maxMonth = 12;
        int minYear = 1;

        // Take and validate month input
        System.out.print("Enter month (1-12): ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer month.");
            input.close();
            System.exit(0);
        }
        int month = input.nextInt();
        if (month < minMonth || month > maxMonth) {
            System.err.println("Invalid Month. Please enter a value between 1 and 12.");
            input.close();
            System.exit(0);
        }

        // Take and validate year input
        System.out.print("Enter year (>= 1): ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer year.");
            input.close();
            System.exit(0);
        }
        int year = input.nextInt();
        if (year < minYear) {
            System.err.println("Invalid Year. Year must be at least 1.");
            input.close();
            System.exit(0);
        }

        // Display the formatted calendar
        CalendarDisplay calendar = new CalendarDisplay();
        calendar.displayCalendar(month, year);

        // Close the Scanner Object
        input.close();
    }
}
