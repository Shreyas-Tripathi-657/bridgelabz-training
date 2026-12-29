// Program to check if a given month and day from command-line arguments fall in Spring Season
class SpringSeason {
    // Method to check if month and day fall between March 20 and June 20 inclusive
    public boolean isSpringSeason(int month, int day) {
        int march = 3;
        int april = 4;
        int may = 5;
        int june = 6;
        int springStartDay = 20;
        int springEndDay = 20;

        boolean isInMarch = (month == march && day >= springStartDay);
        boolean isInAprilOrMay = (month == april || month == may);
        boolean isInJune = (month == june && day <= springEndDay);

        return isInMarch || isInAprilOrMay || isInJune;
    }

    // Method to validate whether month and day form a valid calendar date
    public boolean isValidDate(int month, int day) {
        int minMonth = 1;
        int maxMonth = 12;
        int minDay = 1;
        int[] maxDaysInMonth = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (month < minMonth || month > maxMonth) {
            return false;
        }
        return day >= minDay && day <= maxDaysInMonth[month - 1];
    }

    public static void main(String[] args) {
        // Validate command-line argument count
        int expectedArgs = 2;
        if (args.length != expectedArgs) {
            System.err.println("Invalid Input. Usage: java SpringSeason <month> <day>");
            System.exit(0);
        }

        // Parse command-line arguments safely
        int month = 0;
        int day = 0;
        try {
            month = Integer.parseInt(args[0]);
            day = Integer.parseInt(args[1]);
        } catch (NumberFormatException exception) {
            System.err.println("Invalid Input. Month and day must be integers.");
            System.exit(0);
        }

        // Create object and validate month/day values
        SpringSeason seasonChecker = new SpringSeason();
        if (!seasonChecker.isValidDate(month, day)) {
            System.err.println("Invalid Date. Please provide a valid month (1-12) and day.");
            System.exit(0);
        }

        // Check and display whether the date is in Spring Season
        if (seasonChecker.isSpringSeason(month, day)) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
