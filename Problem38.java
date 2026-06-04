import java.util.*;

public class Problem38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a string :");
        String str = sc.nextLine();
        String d = "";
        int c = 0;
        for (int i = 0; i < str.length(); i++) {
            d = String.valueOf(str.charAt(i));
            if (d.equals(" ")) {
                c++;
            }
        }
        System.out.println("total world is :" + (c + 1));
    }
}