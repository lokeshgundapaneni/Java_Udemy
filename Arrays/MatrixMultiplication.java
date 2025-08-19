package Arrays;

import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows in matrix 1: ");
        int n1 = sc.nextInt();
        System.out.println("Enter the number of columns in matrix 1: ");
        int n2 = sc.nextInt();
        int matrix1[][] = new int[n1][n2];

        System.out.println("Enter the elements of matrix 1:");
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                matrix1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the number of rows in matrix 2: ");
        int n3 = sc.nextInt();
        System.out.println("Enter the number of columns in matrix 2: ");
        int n4 = sc.nextInt();

        // Check if multiplication is possible
        if (n2 != n3) {
            System.out.println("Matrix multiplication is not possible.");
            return;
        }

        int matrix2[][] = new int[n3][n4];

        System.out.println("Enter the elements of matrix 2:");
        for (int i = 0; i < n3; i++) {
            for (int j = 0; j < n4; j++) {
                matrix2[i][j] = sc.nextInt();
            }
        }

        int matrix3[][] = new int[n1][n4];

        // Perform matrix multiplication
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n4; j++) {
                matrix3[i][j] = 0;  // Initialize to 0
                for (int k = 0; k < n2; k++) {
                    matrix3[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }

        // Print the resulting matrix
        System.out.println("Result of matrix multiplication:");
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n4; j++) {
                System.out.print(matrix3[i][j] + " ");
            }
            System.out.println();
        }
    }
}
