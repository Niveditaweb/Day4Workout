import java.util.Scanner;

public class MatrixDiagonal {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter size of square matrix (n x n):");
        int n = s.nextInt();
        int[][] matrix = new int[n][n];
        System.out.println("Enter the matrix elements:");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                matrix[i][j] = s.nextInt();
            }
        }
        System.out.println("Primary Diagonal Elements:");
        for(int i = 0; i < n; i++) {
            System.out.print(matrix[i][i] + " ");
        }
        System.out.println("\nSecondary Diagonal Elements:");
        for(int i = 0; i < n; i++) {
            System.out.print(matrix[i][n - 1 - i] + " ");
        }
    }
}