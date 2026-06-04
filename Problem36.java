import java.util.Scanner;

public class Problem36 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size :");
        int n = sc.nextInt();

        int[] a1 = new int[n];

        System.out.println("Enter elements :");
        for (int i = 0; i < n; i++) {
            a1[i] = sc.nextInt();
        }

        System.out.println("Enter target sum :");
        int k = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {

            int sum = 0;

            for (int j = i; j < n; j++) {

                sum = sum + a1[j];

                if (sum == k) {

                    System.out.println("Subarray Found");

                    for (int x = i; x <= j; x++) {
                        System.out.print(a1[x] + " ");
                    }

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("No Subarray Found");
        }
    }
}