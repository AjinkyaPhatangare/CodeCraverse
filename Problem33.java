import java.util.*;

public class Problem33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a string :");
        String str = sc.nextLine();
        String d = "", e = "";
        String maxChar = "";
        int c = 0, m = 0;
        for (int i = 0; i < str.length(); i++) {
            c = 0;
            d = String.valueOf(str.charAt(i));
            for (int j = 0; j < str.length(); j++) {
                e = String.valueOf(str.charAt(j));
                if (d.equals(e)) {
                    c++;
                }
            }
            if (m < c) {
                m = c;
                maxChar = d;
            }
        }
        System.out.println(maxChar);
    }
}