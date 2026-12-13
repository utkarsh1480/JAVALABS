package DA_LAB;

public class MatrixadditionMultiplication {

    public static void Subtraction(int matrixA[][], int matrixB[][]) {
        int n = matrixA.length;
        int result[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            for(int j = 0; j< n; j++){
             result[i][j] = matrixA[i][j] - matrixB[i][j];
            }

            
        }
        System.out.println("Subtraction of Matrices:");
        printMatrix(result );
       
    }
    public static void main(String[] args) {
        int[][] matrixA = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] matrixB = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };

        int[][] sumMatrix = addMatrices(matrixA, matrixB);
        int[][] productMatrix = multiplyMatrices(matrixA, matrixB);

        System.out.println("Sum of Matrices:");
        printMatrix(sumMatrix);

        System.out.println("\nProduct of Matrices:");
        printMatrix(productMatrix);
        Subtraction(matrixA, matrixB);
    }

    public static int[][] addMatrices(int[][] a, int[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

    public static int[][] multiplyMatrices(int[][] a, int[][] b) {
        int rowsA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
