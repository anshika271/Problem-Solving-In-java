package DSATraining.String;
import java.util.*;
public class strip_character {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        int z=sc.nextInt();
        sc.nextLine();
        String str=sc.nextLine();
        if(str.length()>x){
            str= str.substring(0,x);
        }
        System.out.println(str);
        String s=str.substring(y,z+1);
        System.out.println(s);
    }
}
