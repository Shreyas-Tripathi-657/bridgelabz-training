// Program to calculate BMI and weight status for a team of 10 members using a 2D array and methods
import java.util.Scanner;

class TeamBmiCalculator {
    // Method to compute BMI (weight in kg, height in cm converted to meters) and populate column 2
    public void calculateBmi(double[][] personData) {
        int weightColumn = 0;
        int heightColumn = 1;
        int bmiColumn = 2;
        double cmPerMeter = 100.0;

        for (int i = 0; i < personData.length; i++) {
            double weightKg = personData[i][weightColumn];
            double heightMeters = personData[i][heightColumn] / cmPerMeter;
            personData[i][bmiColumn] = weightKg / (heightMeters * heightMeters);
        }
    }

    // Method to determine BMI status array from populated personData array
    public String[] determineBmiStatuses(double[][] personData) {
        int bmiColumn = 2;
        double underweightLimit = 18.5;
        double normalLimit = 25.0;
        double overweightLimit = 40.0;

        String[] statuses = new String[personData.length];
        for (int i = 0; i < personData.length; i++) {
            double bmi = personData[i][bmiColumn];
            if (bmi < underweightLimit) {
                statuses[i] = "Underweight";
            } else if (bmi < normalLimit) {
                statuses[i] = "Normal";
            } else if (bmi < overweightLimit) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        return statuses;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables and 2D array for 10 members
        int teamSize = 10;
        int numberOfColumns = 3;
        int weightColumn = 0;
        int heightColumn = 1;
        int bmiColumn = 2;
        double minPositiveValue = 0.0;
        double[][] personData = new double[teamSize][numberOfColumns];

        // Take and validate weight (kg) and height (cm) for each team member
        System.out.println("Enter weight (kg) and height (cm) for " + teamSize + " team members:");
        for (int i = 0; i < personData.length; i++) {
            System.out.println("\nMember " + (i + 1) + ":");

            // Validate weight
            System.out.print("Weight (kg): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid weight input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double weight = input.nextDouble();
            if (weight <= minPositiveValue) {
                System.err.println("Invalid weight. Value must be positive.");
                i--;
                continue;
            }

            // Validate height in cm
            System.out.print("Height (cm): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid height input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double height = input.nextDouble();
            if (height <= minPositiveValue) {
                System.err.println("Invalid height. Value must be positive.");
                i--;
                continue;
            }

            personData[i][weightColumn] = weight;
            personData[i][heightColumn] = height;
        }

        // Compute BMI values and status strings using methods
        TeamBmiCalculator bmiCalculator = new TeamBmiCalculator();
        bmiCalculator.calculateBmi(personData);
        String[] statuses = bmiCalculator.determineBmiStatuses(personData);

        // Display final BMI report
        System.out.println("\nTeam BMI Report:");
        for (int i = 0; i < personData.length; i++) {
            System.out.printf(
                "Member %2d -> Height: %.2f cm | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                (i + 1),
                personData[i][heightColumn],
                personData[i][weightColumn],
                personData[i][bmiColumn],
                statuses[i]
            );
        }

        // Close the Scanner Object
        input.close();
    }
}
