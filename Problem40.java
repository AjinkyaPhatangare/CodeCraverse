import java.util.*;

class Problem40 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter row size :");
        int r = sc.nextInt();

        System.out.println("Enter column size :");
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        System.out.println("Enter " + (r * c) + " elements :");

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Boundary Elements :");
        for (int j = 0; j < c; j++) {
            System.out.print(a[0][j] + " ");
        }

        for (int i = 1; i < r; i++) {
            System.out.print(a[i][c - 1] + " ");
        }

        if (r > 1) {
            for (int j = c - 2; j >= 0; j--) {
                System.out.print(a[r - 1][j] + " ");
            }
        }

        if (c > 1) {
            for (int i = r - 2; i > 0; i--) {
                System.out.print(a[i][0] + " ");
            }
        }
    }
}