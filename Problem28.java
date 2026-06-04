import java.util.*;

public class Problem28 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first array size:");
        int n = sc.nextInt();
        System.out.println("Enter second array size:");
        int n1 = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n1];
        ArrayList a1 = new ArrayList();

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter second array elements:");
        for (int i = 0; i < n1; i++) {
            b[i] = sc.nextInt();
        }
        System.out.println("merged array is :");
        for (int i = 0; i < n; i++) {
            a1.add(a[i]);
        }
        for (int i = 0; i < n1; i++) {
            a1.add(b[i]);
        }
        System.out.println(a1);
    }
}