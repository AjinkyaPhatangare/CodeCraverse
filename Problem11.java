import java.util.*;

public class Problem11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String:");
        String a = sc.nextLine();

        System.out.println("Enter The String:");
        String b = sc.nextLine();

        String str1 = a.toLowerCase();
        String str2 = b.toLowerCase();

        char[] a1 = str1.toCharArray();
        char[] b1 = str2.toCharArray();

        Arrays.sort(a1);
        Arrays.sort(b1);

        if (Arrays.equals(a1, b1)) {
            System.out.println("Strings are Anagram");
        } else {
            System.out.println("Strings are not Anahram");
        }
    }
}
