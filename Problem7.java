
import java.util.Scanner;

public class Problem7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Array size:");

        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter Array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Entered Array is:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        int currentsum = 0;
        int maxSum = arr[0];

        for (int i = 0; i < n; i++) {
            currentsum = currentsum + arr[i];
            if (currentsum > maxSum) {
                maxSum = currentsum;
            }
        }
        System.out.println("Maximum sum of subarray is: " + maxSum);
    }
}
