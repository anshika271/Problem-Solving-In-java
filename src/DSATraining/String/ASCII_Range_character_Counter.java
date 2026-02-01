package DSATraining.String;
import java.util.*;
public class ASCII_Range_character_Counter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y=sc.nextInt();
        int z=sc.nextInt();
        sc.nextLine();

        String str = sc.nextLine();

        if (str.length() > x) {
            str = str.substring(0, x);
        }


        System.out.println(str);
           int count =0;
        for(int i=0;i<str.length();i++){
            int ascii=(int)str.charAt(i);
            if(ascii>x && ascii<z){
              count++;
            }
        }
        System.out.println(count);
    }
}



