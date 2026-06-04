import java.util.*;

public class Problem10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String:");
        String n = sc.nextLine();

        String rev = "";
        for (int i = n.length() - 1; i >= 0; i--) {
            rev = rev + n.charAt(i);
        }

        if (n.equals(rev)) {
            System.out.println("String is Palindrome");
        } else {
            System.out.println("String is not Palindrome");
        }
    }
}
