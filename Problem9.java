import java.util.*;

public class Problem9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String:");
        String n = sc.nextLine();

        for (int i = n.length() - 1; i >= 0; i--) {
            System.out.print(n.charAt(i));
        }

    }
}
