// Program to calculate percentage, grade, and remarks for students using 1D arrays
import java.util.Scanner;

class StudentGrades {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables for subjects, marks limits, and grade thresholds
        int minStudents = 1;
        int numberOfSubjects = 3;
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

        // Create arrays to store marks, percentages, grades, and remarks
        double[] physicsMarks = new double[numberOfStudents];
        double[] chemistryMarks = new double[numberOfStudents];
        double[] mathsMarks = new double[numberOfStudents];
        double[] percentages = new double[numberOfStudents];
        char[] grades = new char[numberOfStudents];
        String[] remarks = new String[numberOfStudents];

        // Take user input for Physics, Chemistry, and Maths marks of each student
        System.out.println("\nEnter marks (0 to " + (int) maxMarksPerSubject + ") for each student:");
        for (int i = 0; i < physicsMarks.length; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");

            // Take and validate Physics marks
            System.out.print("Physics marks: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double physics = input.nextDouble();
            if (physics < minMarks || physics > maxMarksPerSubject) {
                System.err.println("Invalid marks. Please enter a value between 0 and " + (int) maxMarksPerSubject + ".");
                i--;
                continue;
            }

            // Take and validate Chemistry marks
            System.out.print("Chemistry marks: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double chemistry = input.nextDouble();
            if (chemistry < minMarks || chemistry > maxMarksPerSubject) {
                System.err.println("Invalid marks. Please enter a value between 0 and " + (int) maxMarksPerSubject + ".");
                i--;
                continue;
            }

            // Take and validate Maths marks
            System.out.print("Maths marks: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double maths = input.nextDouble();
            if (maths < minMarks || maths > maxMarksPerSubject) {
                System.err.println("Invalid marks. Please enter a value between 0 and " + (int) maxMarksPerSubject + ".");
                i--;
                continue;
            }

            // Store validated marks in the arrays
            physicsMarks[i] = physics;
            chemistryMarks[i] = chemistry;
            mathsMarks[i] = maths;
        }

        // Calculate percentage, grade, and remark for each student
        double totalMaxMarks = numberOfSubjects * maxMarksPerSubject;
        for (int i = 0; i < percentages.length; i++) {
            double totalObtained = physicsMarks[i] + chemistryMarks[i] + mathsMarks[i];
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
        for (int i = 0; i < percentages.length; i++) {
            System.out.printf(
                "Student %d -> Physics: %.1f | Chemistry: %.1f | Maths: %.1f | Percentage: %.2f%% | Grade: %c %s%n",
                (i + 1), physicsMarks[i], chemistryMarks[i], mathsMarks[i], percentages[i], grades[i], remarks[i]
            );
        }

        // Close the Scanner Object
        input.close();
    }
}
