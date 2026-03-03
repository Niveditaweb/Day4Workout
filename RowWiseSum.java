import java.util.Scanner;
public class RowWiseSum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int rows = s.nextInt();
        System.out.println("Enter number of columns:");
        int cols = s.nextInt();
        int[][] matrix = new int[rows][cols];
        System.out.println("Enter the matrix elements:");
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                matrix[i][j] = s.nextInt();
            }
        }
        System.out.println("Row-wise sums are:");

        for(int i = 0; i < rows; i++) {
            int sum = 0;   
            for(int j = 0; j < cols; j++) {
                sum += matrix[i][j];
            }
            System.out.println("Sum of row " + i + " = " + sum);
        }
    }
}