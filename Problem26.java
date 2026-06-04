import java.util.*;

public class Problem26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        String str = sc.nextLine();

        TreeSet st = new TreeSet<>();

        String a = "";
        for (int i = 0; i < str.length(); i++) {
            a = String.valueOf(str.charAt(i));
            st.add(a);
        }
        System.out.println("Largest String is:" + st.size());
    }
}
