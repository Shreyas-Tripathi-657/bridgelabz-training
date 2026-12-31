// Program to generate random 2-digit PCM scores, compute rounded stats, grades, and display scorecard
import java.util.Scanner;

class StudentScorecard {
    // Helper method to round a value to 2 decimal places using Math.round()
    public static double roundToTwoDecimals(double value) {
        double scale = 100.0;
        return Math.round(value * scale) / scale;
    }

    // Method to generate random 2-digit PCM scores (10 to 99) for all students
    public static int[][] generatePcmScores(int numberOfStudents) {
        int numberOfSubjects = 3;
        int minScore = 10;
        int scoreRange = 90;
        int[][] scores = new int[numberOfStudents][numberOfSubjects];

        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++) {
                scores[i][j] = (int) (Math.random() * scoreRange) + minScore;
            }
        }
        return scores;
    }

    // Method to calculate total, average, and percentage rounded to 2 decimal places
    public static double[][] calculateTotalsAveragePercentage(int[][] scores) {
        int resultColumns = 3;
        double maxPerSubject = 100.0;
        double percentMultiplier = 100.0;
        double[][] results = new double[scores.length][resultColumns];

        for (int i = 0; i < scores.length; i++) {
            double total = 0.0;
            for (int j = 0; j < scores[i].length; j++) {
                total += scores[i][j];
            }
            double average = total / scores[i].length;
            double percentage = (total / (scores[i].length * maxPerSubject)) * percentMultiplier;

            results[i][0] = roundToTwoDecimals(total);
            results[i][1] = roundToTwoDecimals(average);
            results[i][2] = roundToTwoDecimals(percentage);
        }
        return results;
    }

    // Method to compute grades and remarks in a 2D String array
    public static String[][] calculateGradesAndRemarks(double[][] results) {
        int columns = 2;
        int percentageCol = 2;
        double gradeA = 80.0;
        double gradeB = 70.0;
        double gradeC = 60.0;
        double gradeD = 50.0;
        double gradeE = 40.0;
        String[][] grades = new String[results.length][columns];

        for (int i = 0; i < results.length; i++) {
            double percentage = results[i][percentageCol];
            if (percentage >= gradeA) {
                grades[i][0] = "A";
                grades[i][1] = "(Level 4, above agency-normalized standards)";
            } else if (percentage >= gradeB) {
                grades[i][0] = "B";
                grades[i][1] = "(Level 3, at agency-normalized standards)";
            } else if (percentage >= gradeC) {
                grades[i][0] = "C";
                grades[i][1] = "(Level 2, below, but approaching agency-normalized standards)";
            } else if (percentage >= gradeD) {
                grades[i][0] = "D";
                grades[i][1] = "(Level 1, well below agency-normalized standards)";
            } else if (percentage >= gradeE) {
                grades[i][0] = "E";
                grades[i][1] = "(Level 1-, too below agency-normalized standards)";
            } else {
                grades[i][0] = "R";
                grades[i][1] = "(Remedial standards)";
            }
        }
        return grades;
    }

    // Method to display the student scorecard in tabular format
    public static void displayScorecard(int[][] scores, double[][] results, String[][] grades) {
        System.out.println("\nStu\tPhy\tChem\tMath\tTotal\tAvg\t%\tGrade\tRemarks");
        System.out.println("----------------------------------------------------------------------------------------------------");
        for (int i = 0; i < scores.length; i++) {
            System.out.printf("%d\t%d\t%d\t%d\t%.2f\t%.2f\t%.2f\t%s\t%s%n",
                (i + 1),
                scores[i][0], scores[i][1], scores[i][2],
                results[i][0], results[i][1], results[i][2],
                grades[i][0], grades[i][1]);
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);
        int minStudents = 1;

        try {
            // Take and validate number of students
            System.out.print("Enter the number of students: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid Input. Please enter a valid integer.");
                return;
            }
            int numberOfStudents = input.nextInt();
            if (numberOfStudents < minStudents) {
                System.err.println("Invalid Number. Number of students must be at least 1.");
                return;
            }

            int[][] pcmScores = generatePcmScores(numberOfStudents);
            double[][] results = calculateTotalsAveragePercentage(pcmScores);
            String[][] grades = calculateGradesAndRemarks(results);
            displayScorecard(pcmScores, results, grades);
        } catch (RuntimeException exception) {
            System.err.println("Error processing input: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
