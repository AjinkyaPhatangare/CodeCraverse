import java.util.*;

public class Problem21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a row size of matrix 1:");
        int n = sc.nextInt();
        System.out.println("Enter a column size of matrix 1:");
        int m = sc.nextInt();
        System.out.println("Enter a row size of matrix 2:");
        int p = sc.nextInt();
        System.out.println("Enter a column size of matrix 2:");
        int q = sc.nextInt();

        if (m != p) {
            System.out.println("Matrix multiplication is not possible");
        } else {
            int[][] a = new int[n][m];
            int[][] b = new int[p][q];

            System.out.println("Enter elements in matrix1:");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    a[i][j] = sc.nextInt();
                }
            }
            System.out.println("Enter elements in matrix2:");
            for (int i = 0; i < p; i++) {
                for (int j = 0; j < q; j++) {
                    b[i][j] = sc.nextInt();
                }
            }

            System.out.println("matrix 1 is:");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    System.out.print(a[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println("matrix 2 is:");
            for (int i = 0; i < p; i++) {
                for (int j = 0; j < q; j++) {
                    System.out.print(b[i][j] + " ");
                }
                System.out.println();
            }

            int[][] c = new int[n][q];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < q; j++) {
                    c[i][j] = a[i][j] * b[i][j];
                }
            }
            System.out.println("Multiplication of Matrix:");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < q; j++) {
                    System.out.print(c[i][j] + " ");
                }
                System.out.println();
            }
        }

    }
}
