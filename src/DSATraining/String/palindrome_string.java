package DSATraining.String;
import java.util.*;

public class palindrome_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();  // consume newline
        String str = sc.nextLine();

        if (str.length() > n) {
            str = str.substring(0, n);
        }

        String reversed = new StringBuilder(str).reverse().toString();

        if (str.equals(reversed)) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}
