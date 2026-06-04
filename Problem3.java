import java.util.*;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Array Size:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the Array Elmements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("enterd array is:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        System.out.println("Enter how many times you have to rotate array:");
        int k = sc.nextInt();

        for (int i = 0; i < k; i++) {
            int f = arr[0];
            for (int j = 0; j < n - 1; j++) {
                arr[j] = arr[j + 1];
            }
            arr[n - 1] = f;
        }

        System.out.println("Array after rotation:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
