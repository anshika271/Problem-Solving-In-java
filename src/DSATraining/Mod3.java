package DSATraining;
import java.util.*;
public class Mod3 {
    public static int modd(int a, int b) {
        int count = 0;
        int temp = a;
        while (temp < b) {
            int c = temp;
                int sum = 0;
                while (c > 0) {
                    int rem = c % 10;
                    sum = sum + rem;
                    c = c / 10;
                }
                if (sum % 2 == 0 && sum % 3 == 0) {
                    count++;
                }
            temp++;
        }

        return count;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(modd(a, b));
    }
}
