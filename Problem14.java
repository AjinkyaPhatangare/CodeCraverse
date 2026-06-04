import java.util.*;

public class Problem14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String sen = sc.nextLine();

        int c = 0, max = 0;

        for (int i = 0; i < sen.length(); i++) {
            if (sen.charAt(i) != ' ') {
                c++;
            } else {
                if (max < c) {
                    max = c;
                }
                c = 0;
            }
        }
        if (c > max) {
            max = c;
        }
        System.out.println(max);
    }
}
