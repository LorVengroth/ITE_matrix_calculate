import java.util.Scanner;

public class matrixCalculation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("MATRIX CALCULATOR");


        System.out.print("Enter number of rows: ");
        int r = input.nextInt();
        System.out.print("Enter number of columns: ");
        int c = input.nextInt();


        double[][] A = new double[r][c];
        double[][] B = new double[r][c];


        System.out.println("Enter Matrix A:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                A[i][j] = input.nextDouble();
            }
        }


        System.out.println("Enter Matrix B:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print("B[" + i + "][" + j + "] = ");
                B[i][j] = input.nextDouble();
            }
        }

        // Menu
        System.out.println("Choose operation:");
        System.out.println("1 - Addition");
        System.out.println("2 - Subtraction");
        System.out.println("3 - Multiplication");
        System.out.println("4 - Transpose");
        System.out.print("Enter choice: ");
        int choice = input.nextInt();

        if (choice == 1) {
            // Addition
            double[][] result = new double[r][c];
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    result[i][j] = A[i][j] + B[i][j];
                }
            }
            // Print result
            System.out.println("\nResult (A + B):");
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }
        }
        else if (choice == 2) {
            // Subtraction
            double[][] result = new double[r][c];
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    result[i][j] = A[i][j] - B[i][j];
                }
            }
            System.out.println("\nResult (A - B):");
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }
        }
        else if (choice == 3) {
            // Multiplication
            if (c != r) {
                System.out.println("Cannot multiply! Columns of A must equal rows of B.");
            } else {
                double[][] result = new double[r][r];
                for (int i = 0; i < r; i++) {
                    for (int j = 0; j < r; j++) {
                        for (int k = 0; k < c; k++) {
                            result[i][j] += A[i][k] * B[k][j];
                        }
                    }
                }
                System.out.println("\nResult (A x B):");
                for (int i = 0; i < r; i++) {
                    for (int j = 0; j < r; j++) {
                        System.out.print(result[i][j] + " ");
                    }
                    System.out.println();
                }
            }
        }
        else if (choice == 4) {
            // Transpose of Matrix A
            double[][] result = new double[c][r];
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    result[j][i] = A[i][j];
                }
            }
            System.out.println("\nTranspose of A:");
            for (int i = 0; i < c; i++) {
                for (int j = 0; j < r; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }
        }
        else {
            System.out.println("Invalid choice");
        }

        input.close();
    }
}
