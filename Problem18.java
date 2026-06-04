import java.util.*;

public class Problem18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashSet<Character> hs = new HashSet<>();

        System.out.println("Enter the String:");
        String n = sc.nextLine();

        for (int i = 0; i < n.length(); i++) {
            char ch = n.charAt(i);

            if (!hs.add(ch)) {
                System.out.print(ch);
            }
        }
    }
}
