// Program to calculate percentage, grade, and remarks for students using a 2D array for marks
import java.util.Scanner;

class StudentGrades2D {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables for subjects, marks limits, and grade thresholds
        String[] subjectNames = {"Physics", "Chemistry", "Maths"};
        int minStudents = 1;
        int numberOfSubjects = subjectNames.length;
        int physicsIndex = 0;
        int chemistryIndex = 1;
        int mathsIndex = 2;
        double minMarks = 0.0;
        double maxMarksPerSubject = 100.0;
        double percentMultiplier = 100.0;
        double gradeAThreshold = 80.0;
        double gradeBThreshold = 70.0;
        double gradeCThreshold = 60.0;
        double gradeDThreshold = 50.0;
        double gradeEThreshold = 40.0;

        // Take user input for the number of students
        System.out.print("Enter the number of students: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int numberOfStudents = input.nextInt();

        // Validate that the number of students is positive
        if (numberOfStudents < minStudents) {
            System.err.println("Invalid Number. Number of students must be at least 1.");
            input.close();
            System.exit(0);
        }

        // Create a 2D array for marks and 1D arrays for percentages, grades, and remarks
        double[][] marks = new double[numberOfStudents][numberOfSubjects];
        double[] percentages = new double[numberOfStudents];
        char[] grades = new char[numberOfStudents];
        String[] remarks = new String[numberOfStudents];

        // Take user input for each student's marks in Physics, Chemistry, and Maths
        System.out.println("\nEnter marks (0 to " + (int) maxMarksPerSubject + ") for each student:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print(subjectNames[j] + " marks: ");

                // Validate that the entered value is numeric
                if (!input.hasNextDouble()) {
                    System.err.println("Invalid input. Please enter a numeric value.");
                    input.next();
                    j--;
                    continue;
                }

                double score = input.nextDouble();

                // Validate that the marks are non-negative and within the maximum limit
                if (score < minMarks || score > maxMarksPerSubject) {
                    System.err.println("Invalid marks. Please enter a value between 0 and " + (int) maxMarksPerSubject + ".");
                    j--;
                    continue;
                }

                marks[i][j] = score;
            }
        }

        // Calculate percentage, grade, and remark using the 2D marks array
        double totalMaxMarks = numberOfSubjects * maxMarksPerSubject;
        for (int i = 0; i < marks.length; i++) {
            double totalObtained = 0.0;
            for (int j = 0; j < marks[i].length; j++) {
                totalObtained += marks[i][j];
            }

            double percentage = (totalObtained / totalMaxMarks) * percentMultiplier;
            percentages[i] = percentage;

            if (percentage >= gradeAThreshold) {
                grades[i] = 'A';
                remarks[i] = "(Level 4, above agency-normalized standards)";
            } else if (percentage >= gradeBThreshold) {
                grades[i] = 'B';
                remarks[i] = "(Level 3, at agency-normalized standards)";
            } else if (percentage >= gradeCThreshold) {
                grades[i] = 'C';
                remarks[i] = "(Level 2, below, but approaching agency-normalized standards)";
            } else if (percentage >= gradeDThreshold) {
                grades[i] = 'D';
                remarks[i] = "(Level 1, well below agency-normalized standards)";
            } else if (percentage >= gradeEThreshold) {
                grades[i] = 'E';
                remarks[i] = "(Level 1-, too below agency-normalized standards)";
            } else {
                grades[i] = 'R';
                remarks[i] = "(Remedial standards)";
            }
        }

        // Display marks, percentage, grade, and remarks for each student
        System.out.println("\nStudent Grade Report:");
        for (int i = 0; i < marks.length; i++) {
            System.out.printf(
                "Student %d -> Physics: %.1f | Chemistry: %.1f | Maths: %.1f | Percentage: %.2f%% | Grade: %c %s%n",
                (i + 1),
                marks[i][physicsIndex],
                marks[i][chemistryIndex],
                marks[i][mathsIndex],
                percentages[i],
                grades[i],
                remarks[i]
            );
        }

        // Close the Scanner Object
        input.close();
    }
}
