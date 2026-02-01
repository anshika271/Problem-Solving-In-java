package DSATraining.String;
import java.util.*;
public class rotation_of_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        sc.nextLine();
        String s = sc.nextLine();
        if (s.length() > x) {
            s = s.substring(0, x);
        }
        System.out.println(s);
int n=s.length();
        int d = sc.nextInt();
        //left rotation
        String rotated = s.substring(d) + s.substring(0, d);
        System.out.println(rotated);
        //right rotation
        String rotated1=s.substring(n-d)+s.substring(0,n-d);
        System.out.println(rotated1);
    }
}
