// Program to calculate bonus, new salary, and total payout for 10 employees of Zara
import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables for employee count, threshold, and bonus rates
        int numberOfEmployees = 10;
        double serviceThresholdYears = 5.0;
        double highBonusRate = 0.05;
        double lowBonusRate = 0.02;
        double minSalary = 0.0;
        double minYearsOfService = 0.0;

        // Declare arrays to store old salary, years of service, bonus, and new salary
        double[] salaries = new double[numberOfEmployees];
        double[] yearsOfService = new double[numberOfEmployees];
        double[] bonuses = new double[numberOfEmployees];
        double[] newSalaries = new double[numberOfEmployees];

        // Declare variables to store totals
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Take user input for salary and years of service for all 10 employees
        System.out.println("Enter salary and years of service for " + numberOfEmployees + " employees:");
        for (int i = 0; i < salaries.length; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");

            // Take and validate salary input
            System.out.print("Enter salary: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid salary input. Please enter a numeric value and try again.");
                input.next();
                i--;
                continue;
            }
            double salary = input.nextDouble();
            if (salary <= minSalary) {
                System.err.println("Invalid salary. Salary must be greater than 0. Please enter again.");
                i--;
                continue;
            }

            // Take and validate years of service input
            System.out.print("Enter years of service: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid years of service input. Please enter a numeric value and try again.");
                input.next();
                i--;
                continue;
            }
            double years = input.nextDouble();
            if (years < minYearsOfService) {
                System.err.println("Invalid years of service. Value cannot be negative. Please enter again.");
                i--;
                continue;
            }

            // Save validated inputs into the arrays
            salaries[i] = salary;
            yearsOfService[i] = years;
        }

        // Calculate bonus, new salary, and cumulative totals for each employee
        for (int i = 0; i < salaries.length; i++) {
            double bonusRate = (yearsOfService[i] > serviceThresholdYears) ? highBonusRate : lowBonusRate;
            bonuses[i] = salaries[i] * bonusRate;
            newSalaries[i] = salaries[i] + bonuses[i];

            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        // Display individual employee bonus details
        System.out.println("\nEmployee Bonus Breakdown:");
        for (int i = 0; i < salaries.length; i++) {
            System.out.printf(
                "Employee %2d -> Old Salary: %.2f | Years: %.1f | Bonus: %.2f | New Salary: %.2f%n",
                (i + 1), salaries[i], yearsOfService[i], bonuses[i], newSalaries[i]
            );
        }

        // Display total bonus payout, total old salary, and total new salary
        System.out.println("\nZara Company Totals:");
        System.out.printf("Total Old Salary: %.2f%n", totalOldSalary);
        System.out.printf("Total Bonus Payout: %.2f%n", totalBonus);
        System.out.printf("Total New Salary: %.2f%n", totalNewSalary);

        // Close the Scanner Object
        input.close();
    }
}
