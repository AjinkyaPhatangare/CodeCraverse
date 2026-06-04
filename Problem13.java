
import java.util.Scanner;

public class Problem13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String:");
        String n = sc.nextLine();

        int c;

        for (int i = 0; i < n.length(); i++) {
            c = 1;
            while (i < n.length() - 1 && n.charAt(i) == n.charAt(i + 1)) {
                c++;
                i++;
            }
            System.out.println(n.charAt(i) + " " + c);
        }

    }
}
