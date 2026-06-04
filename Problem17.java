import java.util.*;

public class Problem17 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");

        String str = sc.nextLine();

        String result = str.replace(" ", "");

        System.out.println("String After Removing Spaces:");

        System.out.println(result);
    }
}