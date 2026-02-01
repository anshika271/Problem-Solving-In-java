package DSATraining.String;
import java.util.*;
public class insert_string_at_intervals {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x1=sc.nextInt();
        sc.nextLine();
        String s=sc.nextLine();
        String ss="";
        int count=0;
        for(int i=0;i<s.length();i++) {
            ss = ss + s.charAt(i);
            count++;
            if (count == x1) {
                ss = ss + "x";
                ss = ss + s.charAt(i);
                count=0;
            }

        }
        System.out.println(ss);

    }
}
