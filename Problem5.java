import java.util.*;

public class Problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Size:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter Array Elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Entered Array is:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        System.out.println("Enter the Element to search:");
        int k = sc.nextInt();

        int min = 0;
        int max = arr.length - 1;

        while (min <= max) {
            int mid = (min + max) / 2;
            if (arr[mid] == k) {
                System.out.println("Element found at index:" + mid);
                break;
            } else if (arr[mid] < k) {
                min = mid + 1;
            } else {
                max = mid - 1;
            }
        }
    }
}
