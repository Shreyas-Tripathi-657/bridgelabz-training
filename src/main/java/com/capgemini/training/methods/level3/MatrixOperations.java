// Program to perform random matrix operations: add, subtract, multiply, transpose, determinant, and inverse
class MatrixOperations {
    // Method to create a random integer matrix of given dimensions (values 1 to 9)
    public int[][] createRandomMatrix(int rows, int columns) {
        int minVal = 1;
        int range = 9;
        int[][] matrix = new int[rows][columns];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = (int) (Math.random() * range) + minVal;
            }
        }
        return matrix;
    }

    // Method to add two matrices of identical dimensions
    public int[][] addMatrices(int[][] first, int[][] second) {
        int rows = first.length;
        int cols = first[0].length;
        if (rows != second.length || cols != second[0].length) {
            return null;
        }

        int[][] sum = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum[i][j] = first[i][j] + second[i][j];
            }
        }
        return sum;
    }

    // Method to subtract second matrix from first matrix
    public int[][] subtractMatrices(int[][] first, int[][] second) {
        int rows = first.length;
        int cols = first[0].length;
        if (rows != second.length || cols != second[0].length) {
            return null;
        }

        int[][] diff = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                diff[i][j] = first[i][j] - second[i][j];
            }
        }
        return diff;
    }

    // Method to multiply two compatible matrices (first cols == second rows)
    public int[][] multiplyMatrices(int[][] first, int[][] second) {
        int firstRows = first.length;
        int firstCols = first[0].length;
        int secondRows = second.length;
        int secondCols = second[0].length;
        if (firstCols != secondRows) {
            return null;
        }

        int[][] product = new int[firstRows][secondCols];
        for (int i = 0; i < firstRows; i++) {
            for (int j = 0; j < secondCols; j++) {
                int cellSum = 0;
                for (int k = 0; k < firstCols; k++) {
                    cellSum += first[i][k] * second[k][j];
                }
                product[i][j] = cellSum;
            }
        }
        return product;
    }

    // Method to find the transpose of a matrix
    public int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] transpose = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }
        return transpose;
    }

    // Method to find the determinant of a 2x2 matrix
    public int determinant2x2(int[][] matrix) {
        return (matrix[0][0] * matrix[1][1]) - (matrix[0][1] * matrix[1][0]);
    }

    // Method to find the determinant of a 3x3 matrix using cofactor expansion
    public int determinant3x3(int[][] matrix) {
        int term1 = matrix[0][0] * ((matrix[1][1] * matrix[2][2]) - (matrix[1][2] * matrix[2][1]));
        int term2 = matrix[0][1] * ((matrix[1][0] * matrix[2][2]) - (matrix[1][2] * matrix[2][0]));
        int term3 = matrix[0][2] * ((matrix[1][0] * matrix[2][1]) - (matrix[1][1] * matrix[2][0]));
        return term1 - term2 + term3;
    }

    // Method to find the inverse of a 2x2 matrix (returns null if singular)
    public double[][] inverse2x2(int[][] matrix) {
        int det = determinant2x2(matrix);
        if (det == 0) {
            return null;
        }
        double detDouble = det;
        double[][] inverse = new double[2][2];
        inverse[0][0] = matrix[1][1] / detDouble;
        inverse[0][1] = -matrix[0][1] / detDouble;
        inverse[1][0] = -matrix[1][0] / detDouble;
        inverse[1][1] = matrix[0][0] / detDouble;
        return inverse;
    }

    // Method to find the inverse of a 3x3 matrix via adjugate / determinant (returns null if singular)
    public double[][] inverse3x3(int[][] matrix) {
        int det = determinant3x3(matrix);
        if (det == 0) {
            return null;
        }
        double detDouble = det;
        double[][] cofactors = new double[3][3];

        cofactors[0][0] = (matrix[1][1] * matrix[2][2]) - (matrix[1][2] * matrix[2][1]);
        cofactors[0][1] = -((matrix[1][0] * matrix[2][2]) - (matrix[1][2] * matrix[2][0]));
        cofactors[0][2] = (matrix[1][0] * matrix[2][1]) - (matrix[1][1] * matrix[2][0]);

        cofactors[1][0] = -((matrix[0][1] * matrix[2][2]) - (matrix[0][2] * matrix[2][1]));
        cofactors[1][1] = (matrix[0][0] * matrix[2][2]) - (matrix[0][2] * matrix[2][0]);
        cofactors[1][2] = -((matrix[0][0] * matrix[2][1]) - (matrix[0][1] * matrix[2][0]));

        cofactors[2][0] = (matrix[0][1] * matrix[1][2]) - (matrix[0][2] * matrix[1][1]);
        cofactors[2][1] = -((matrix[0][0] * matrix[1][2]) - (matrix[0][2] * matrix[1][0]));
        cofactors[2][2] = (matrix[0][0] * matrix[1][1]) - (matrix[0][1] * matrix[1][0]);

        // Transpose cofactor matrix to get adjugate and divide by determinant
        double[][] inverse = new double[3][3];
        for (int i = 0; i < inverse.length; i++) {
            for (int j = 0; j < inverse[i].length; j++) {
                inverse[j][i] = cofactors[i][j] / detDouble;
            }
        }
        return inverse;
    }

    // Method to display an integer matrix
    public void displayMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }

    // Overloaded method to display a floating-point matrix
    public void displayMatrix(double[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%8.4f", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MatrixOperations ops = new MatrixOperations();

        // 1. Addition and Subtraction on random 3x3 matrices
        int[][] matrixA = ops.createRandomMatrix(3, 3);
        int[][] matrixB = ops.createRandomMatrix(3, 3);
        System.out.println("Matrix A (3x3):");
        ops.displayMatrix(matrixA);
        System.out.println("\nMatrix B (3x3):");
        ops.displayMatrix(matrixB);
        System.out.println("\nA + B:");
        ops.displayMatrix(ops.addMatrices(matrixA, matrixB));
        System.out.println("\nA - B:");
        ops.displayMatrix(ops.subtractMatrices(matrixA, matrixB));

        // 2. Rectangular Multiplication (2x3 and 3x2) for both AB and BA
        int[][] rectA = ops.createRandomMatrix(2, 3);
        int[][] rectB = ops.createRandomMatrix(3, 2);
        System.out.println("\nRectangular Matrix P (2x3):");
        ops.displayMatrix(rectA);
        System.out.println("\nRectangular Matrix Q (3x2):");
        ops.displayMatrix(rectB);
        System.out.println("\nP * Q (2x2):");
        ops.displayMatrix(ops.multiplyMatrices(rectA, rectB));
        System.out.println("\nQ * P (3x3):");
        ops.displayMatrix(ops.multiplyMatrices(rectB, rectA));

        // 3. Transpose of Matrix A
        System.out.println("\nTranspose of Matrix A:");
        ops.displayMatrix(ops.transposeMatrix(matrixA));

        // 4. Determinant and Inverse of random 2x2 matrix
        int[][] matrix2x2 = ops.createRandomMatrix(2, 2);
        int det2 = ops.determinant2x2(matrix2x2);
        System.out.println("\nRandom 2x2 Matrix:");
        ops.displayMatrix(matrix2x2);
        System.out.println("Determinant (2x2): " + det2);
        double[][] inv2 = ops.inverse2x2(matrix2x2);
        if (inv2 == null) {
            System.out.println("Inverse (2x2): Does not exist (singular matrix).");
        } else {
            System.out.println("Inverse (2x2):");
            ops.displayMatrix(inv2);
        }

        // 5. Determinant and Inverse of Matrix A (3x3)
        int det3 = ops.determinant3x3(matrixA);
        System.out.println("\nDeterminant of Matrix A (3x3): " + det3);
        double[][] inv3 = ops.inverse3x3(matrixA);
        if (inv3 == null) {
            System.out.println("Inverse (3x3): Does not exist (singular matrix).");
        } else {
            System.out.println("Inverse of Matrix A (3x3):");
            ops.displayMatrix(inv3);
        }
    }
}
