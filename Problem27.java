import java.util.*;

public class Problem27 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int total = 0, sum = 0;
        for (int i = 1; i <= n; i++) {
            total += i;
        }
        for (int i = 0; i < n - 1; i++) {
            sum += arr[i];
        }

        System.out.println("Missing Number is: " + (total - sum));
    }
}