import java.util.*;

public class function {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows:");
        int rows = sc.nextInt();
        System.out.println("Enter the columns:");
        int col = sc.nextInt();

        int[][] mat1 = new int[rows][col];
        int[][] mat2 = new int[rows][col];
        int[][] sum = new int[rows][col];

        System.out.println("Enter the elements of first matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                mat1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the elements of second matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                mat2[i][j] = sc.nextInt();
            }
        }

        // Calculating the sum
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                sum[i][j] = mat1[i][j] + mat2[i][j];
            }
        }

        // Printing the result in matrix form
        System.out.println("Sum of the matrices:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println(); // New line after each row
        }
    }
}
