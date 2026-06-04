import java.util.*;

public class Problem16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String n = sc.nextLine();

        int v = 0;
        int c = 0;

        for (int i = 0; i < n.length(); i++) {
            if (n.charAt(i) == 'a' || n.charAt(i) == 'e' || n.charAt(i) == 'i' || n.charAt(i) == 'o'
                    || n.charAt(i) == 'u') {
                v++;
            } else if (n.charAt(i) >= 'a' && n.charAt(i) <= 'z') {
                c++;
            }
        }
        System.out.println("Vowels: " + v);
        System.out.println("Consonants: " + c);
    }
}
