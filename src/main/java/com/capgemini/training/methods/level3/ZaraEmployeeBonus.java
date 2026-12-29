// Program to generate random 5-digit salaries and years of service for 10 Zara employees and calculate bonus totals
class ZaraEmployeeBonus {
    // Method to generate random 5-digit salary and years of service (1-10) in a 2D array
    public double[][] generateEmployeeData(int numberOfEmployees) {
        int columns = 2;
        int salaryColumn = 0;
        int yearsColumn = 1;
        int minSalary = 10000;
        int salaryRange = 90000;
        int minYears = 1;
        int yearsRange = 10;

        double[][] employeeData = new double[numberOfEmployees][columns];
        for (int i = 0; i < employeeData.length; i++) {
            employeeData[i][salaryColumn] = (int) (Math.random() * salaryRange) + minSalary;
            employeeData[i][yearsColumn] = (int) (Math.random() * yearsRange) + minYears;
        }
        return employeeData;
    }

    // Method to calculate new salary (col 0) and bonus amount (col 1) for each employee
    public double[][] calculateBonusAndNewSalary(double[][] employeeData) {
        int columns = 2;
        int salaryColumn = 0;
        int yearsColumn = 1;
        int newSalaryColumn = 0;
        int bonusColumn = 1;
        double thresholdYears = 5.0;
        double highBonusRate = 0.05;
        double lowBonusRate = 0.02;

        double[][] updatedData = new double[employeeData.length][columns];
        for (int i = 0; i < employeeData.length; i++) {
            double oldSalary = employeeData[i][salaryColumn];
            double years = employeeData[i][yearsColumn];
            double bonusRate = (years > thresholdYears) ? highBonusRate : lowBonusRate;
            double bonus = oldSalary * bonusRate;

            updatedData[i][newSalaryColumn] = oldSalary + bonus;
            updatedData[i][bonusColumn] = bonus;
        }
        return updatedData;
    }

    // Method to compute totals and display all employee data in a tabular format
    public void calculateTotalsAndDisplay(double[][] employeeData, double[][] updatedData) {
        int salaryColumn = 0;
        int yearsColumn = 1;
        int newSalaryColumn = 0;
        int bonusColumn = 1;

        double totalOldSalary = 0.0;
        double totalBonus = 0.0;
        double totalNewSalary = 0.0;

        System.out.println("Emp\tOld Salary\tYears\tBonus\t\tNew Salary");
        System.out.println("------------------------------------------------------------");
        for (int i = 0; i < employeeData.length; i++) {
            double oldSalary = employeeData[i][salaryColumn];
            double years = employeeData[i][yearsColumn];
            double bonus = updatedData[i][bonusColumn];
            double newSalary = updatedData[i][newSalaryColumn];

            totalOldSalary += oldSalary;
            totalBonus += bonus;
            totalNewSalary += newSalary;

            System.out.printf("%d\t%.2f\t%.0f\t%.2f\t\t%.2f%n", (i + 1), oldSalary, years, bonus, newSalary);
        }

        System.out.println("------------------------------------------------------------");
        System.out.printf("Total\t%.2f\t-\t%.2f\t%.2f%n", totalOldSalary, totalBonus, totalNewSalary);
    }

    public static void main(String[] args) {
        // Declare fixed number of employees
        int numberOfEmployees = 10;

        // Generate data, compute bonuses, and display tabular report
        ZaraEmployeeBonus bonusCalculator = new ZaraEmployeeBonus();
        double[][] employeeData = bonusCalculator.generateEmployeeData(numberOfEmployees);
        double[][] updatedData = bonusCalculator.calculateBonusAndNewSalary(employeeData);
        bonusCalculator.calculateTotalsAndDisplay(employeeData, updatedData);
    }
}
