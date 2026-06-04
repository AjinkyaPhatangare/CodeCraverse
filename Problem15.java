import java.util.*;

public class Problem15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String n = sc.nextLine();

        for (int i = 0; i < n.length(); i++) {
            if (n.charAt(i) >= 'A' && n.charAt(i) <= 'Z') {
                char a = n.charAt(i);
                System.out.println(Character.toLowerCase(a));
            } else {
                char b = n.charAt(i);
                System.out.println(Character.toUpperCase(b));
            }
        }
    }
}
