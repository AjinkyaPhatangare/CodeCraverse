import java.util.*;

public class Problem29 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first array size:");
        int n = sc.nextInt();
        System.out.println("Enter second array size:");
        int n1 = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n1];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter second array elements:");
        for (int i = 0; i < n1; i++) {
            b[i] = sc.nextInt();
        }

        int flag = 0;

        System.out.println("Common Elements are:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n1; j++) {
                if (a[i] == b[j]) {
                    System.out.println(a[i]);
                    flag = 1;
                    break;
                }
            }
        }
        if (flag == 0) {
            System.out.println("No Common Elements");
        }
    }
}