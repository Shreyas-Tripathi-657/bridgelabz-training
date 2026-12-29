// Program to generate random 2-digit PCM scores for students and display scorecard with grades and remarks
import java.util.Scanner;

class StudentScorecard {
    // Method to round a value to 2 decimal places using Math.round()
    public double roundToTwoDecimals(double value) {
        double scale = 100.0;
        return Math.round(value * scale) / scale;
    }

    // Method to generate random 2-digit PCM scores (10-99) for all students
    public int[][] generatePcmScores(int numberOfStudents) {
        int numberOfSubjects = 3;
        int minTwoDigit = 10;
        int range = 90;

        int[][] pcmScores = new int[numberOfStudents][numberOfSubjects];
        for (int i = 0; i < pcmScores.length; i++) {
            for (int j = 0; j < pcmScores[i].length; j++) {
                pcmScores[i][j] = (int) (Math.random() * range) + minTwoDigit;
            }
        }
        return pcmScores;
    }

    // Method to calculate total (col 0), average (col 1), and percentage (col 2) rounded to 2 digits
    public double[][] calculateResults(int[][] pcmScores) {
        int resultColumns = 3;
        int totalColumn = 0;
        int averageColumn = 1;
        int percentageColumn = 2;
        double maxMarksPerSubject = 100.0;
        double percentMultiplier = 100.0;

        double[][] results = new double[pcmScores.length][resultColumns];
        for (int i = 0; i < pcmScores.length; i++) {
            double total = 0.0;
            for (int j = 0; j < pcmScores[i].length; j++) {
                total += pcmScores[i][j];
            }
            double average = total / pcmScores[i].length;
            double maxTotal = pcmScores[i].length * maxMarksPerSubject;
            double percentage = (total / maxTotal) * percentMultiplier;

            results[i][totalColumn] = roundToTwoDecimals(total);
            results[i][averageColumn] = roundToTwoDecimals(average);
            results[i][percentageColumn] = roundToTwoDecimals(percentage);
        }
        return results;
    }

    // Method to map percentage to letter grade
    public char getGrade(double percentage) {
        double gradeA = 80.0;
        double gradeB = 70.0;
        double gradeC = 60.0;
        double gradeD = 50.0;
        double gradeE = 40.0;

        if (percentage >= gradeA) {
            return 'A';
        } else if (percentage >= gradeB) {
            return 'B';
        } else if (percentage >= gradeC) {
            return 'C';
        } else if (percentage >= gradeD) {
            return 'D';
        } else if (percentage >= gradeE) {
            return 'E';
        } else {
            return 'R';
        }
    }

    // Method to map letter grade to official remarks
    public String getRemark(char grade) {
        switch (grade) {
            case 'A':
                return "(Level 4, above agency-normalized standards)";
            case 'B':
                return "(Level 3, at agency-normalized standards)";
            case 'C':
                return "(Level 2, below, but approaching agency-normalized standards)";
            case 'D':
                return "(Level 1, well below agency-normalized standards)";
            case 'E':
                return "(Level 1-, too below agency-normalized standards)";
            default:
                return "(Remedial standards)";
        }
    }

    // Method to display the scorecard table using tabs
    public void displayScorecard(int[][] pcmScores, double[][] results) {
        System.out.println("\nStu\tPhy\tChem\tMath\tTotal\tAvg\t%\tGrade\tRemarks");
        System.out.println("----------------------------------------------------------------------------------------------------");
        for (int i = 0; i < pcmScores.length; i++) {
            double percentage = results[i][2];
            char grade = getGrade(percentage);
            String remark = getRemark(grade);

            System.out.println(
                (i + 1) + "\t"
                + pcmScores[i][0] + "\t"
                + pcmScores[i][1] + "\t"
                + pcmScores[i][2] + "\t"
                + String.format("%.2f", results[i][0]) + "\t"
                + String.format("%.2f", results[i][1]) + "\t"
                + String.format("%.2f", percentage) + "\t"
                + grade + "\t"
                + remark
            );
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);
        int minStudents = 1;

        // Take and validate number of students input
        System.out.print("Enter the number of students: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int numberOfStudents = input.nextInt();
        if (numberOfStudents < minStudents) {
            System.err.println("Invalid Number. Number of students must be at least 1.");
            input.close();
            System.exit(0);
        }

        // Generate random PCM scores, calculate results, and display scorecard
        StudentScorecard scorecard = new StudentScorecard();
        int[][] pcmScores = scorecard.generatePcmScores(numberOfStudents);
        double[][] results = scorecard.calculateResults(pcmScores);
        scorecard.displayScorecard(pcmScores, results);

        // Close the Scanner Object
        input.close();
    }
}
