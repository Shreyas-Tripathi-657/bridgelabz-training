// Program to create a 2D array (matrix) and copy its elements into a 1D array
import java.util.Scanner;

class MatrixTo1DArray {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variable for minimum dimension validation
        int minDimension = 1;

        // Take user input for the number of rows
        System.out.print("Enter the number of rows: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer for rows.");
            input.close();
            System.exit(0);
        }
        int rows = input.nextInt();

        // Validate rows dimension
        if (rows < minDimension) {
            System.err.println("Invalid number of rows. Must be at least 1.");
            input.close();
            System.exit(0);
        }

        // Take user input for the number of columns
        System.out.print("Enter the number of columns: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid Input. Please enter a valid integer for columns.");
            input.close();
            System.exit(0);
        }
        int columns = input.nextInt();

        // Validate columns dimension
        if (columns < minDimension) {
            System.err.println("Invalid number of columns. Must be at least 1.");
            input.close();
            System.exit(0);
        }

        // Create the 2D array (matrix)
        int[][] matrix = new int[rows][columns];

        // Take user input for all elements of the 2D matrix
        System.out.println("Enter the elements of the " + rows + "x" + columns + " matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");

                // Validate that each matrix element is an integer
                if (!input.hasNextInt()) {
                    System.err.println("Invalid input. Please enter a valid integer.");
                    input.next();
                    j--;
                    continue;
                }

                matrix[i][j] = input.nextInt();
            }
        }

        // Create a 1D array to store all elements of the matrix
        int[] singleArray = new int[rows * columns];
        int index = 0;

        // Copy elements from the 2D matrix to the 1D array using nested loops
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                singleArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display the original 2D matrix
        System.out.println("\n2D Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Display the copied 1D array
        System.out.print("\nCopied 1D Array: ");
        for (int i = 0; i < singleArray.length; i++) {
            System.out.print(singleArray[i] + " ");
        }
        System.out.println();

        // Close the Scanner Object
        input.close();
    }
}
