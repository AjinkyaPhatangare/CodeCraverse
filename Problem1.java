import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Array Size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter Array Element:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Entered Array is:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        int largest = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        int secondLargest = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }
        System.out.println("Second Largest Element is:" + secondLargest);
    }
}
