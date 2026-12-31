// Program to calculate and display BMI and weight status for a team of 10 members using 2D arrays
import java.util.Scanner;

class TeamBmiReport {
    // Method to compute BMI and weight status for one person given weight (kg) and height (cm)
    public static String[] computeBmiAndStatus(double weightKg, double heightCm) {
        double cmPerMeter = 100.0;
        double underweightLimit = 18.5;
        double normalLimit = 25.0;
        double overweightLimit = 40.0;

        double heightMeters = heightCm / cmPerMeter;
        double bmi = weightKg / (heightMeters * heightMeters);
        String status;

        if (bmi < underweightLimit) {
            status = "Underweight";
        } else if (bmi < normalLimit) {
            status = "Normal";
        } else if (bmi < overweightLimit) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        return new String[]{String.format("%.2f", bmi), status};
    }

    // Method that takes 2D weight/height array and returns 2D String report {height, weight, BMI, status}
    public static String[][] buildBmiReport(double[][] personData) {
        int weightCol = 0;
        int heightCol = 1;
        int reportColumns = 4;
        String[][] report = new String[personData.length][reportColumns];

        for (int i = 0; i < personData.length; i++) {
            double weight = personData[i][weightCol];
            double height = personData[i][heightCol];
            String[] bmiAndStatus = computeBmiAndStatus(weight, height);

            report[i][0] = String.format("%.2f", height);
            report[i][1] = String.format("%.2f", weight);
            report[i][2] = bmiAndStatus[0];
            report[i][3] = bmiAndStatus[1];
        }
        return report;
    }

    // Method to display the 2D String report in tabular format
    public static void displayBmiReport(String[][] report) {
        System.out.println("\nPerson\tHeight (cm)\tWeight (kg)\tBMI\tStatus");
        System.out.println("------------------------------------------------------------");
        for (int i = 0; i < report.length; i++) {
            System.out.printf("%d\t%s\t\t%s\t\t%s\t%s%n",
                (i + 1), report[i][0], report[i][1], report[i][2], report[i][3]);
        }
    }

    // Method to read validated weight (kg) and height (cm) for all team members
    public static double[][] readTeamMeasurements(Scanner input, int teamSize) {
        int inputColumns = 2;
        double minPositiveValue = 0.0;
        double[][] measurements = new double[teamSize][inputColumns];

        for (int i = 0; i < measurements.length; i++) {
            System.out.println("\nMember " + (i + 1) + ":");

            // Validate weight
            System.out.print("Enter weight (kg): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid weight input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double weight = input.nextDouble();
            if (weight <= minPositiveValue) {
                System.err.println("Invalid weight. Must be greater than 0.");
                i--;
                continue;
            }

            // Validate height
            System.out.print("Enter height (cm): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid height input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double height = input.nextDouble();
            if (height <= minPositiveValue) {
                System.err.println("Invalid height. Must be greater than 0.");
                i--;
                continue;
            }

            measurements[i][0] = weight;
            measurements[i][1] = height;
        }
        return measurements;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);
        int teamSize = 10;

        try {
            System.out.println("Enter weight (kg) and height (cm) for " + teamSize + " team members:");
            double[][] measurements = readTeamMeasurements(input, teamSize);
            String[][] bmiReport = buildBmiReport(measurements);
            displayBmiReport(bmiReport);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
