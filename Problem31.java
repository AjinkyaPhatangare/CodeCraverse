import java.util.*;

public class Problem31 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        ArrayList<Character> list = new ArrayList<>();

        for (int i = 0; i < str.length(); i++) {
            list.add(str.charAt(i));
        }

        Collections.sort(list);

        System.out.println("Sorted String:");

        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
        }
    }
}