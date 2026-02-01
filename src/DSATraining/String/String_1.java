package DSATraining.String;
import java.util.*;
public class String_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//      String s="Anshika Mishra";
//        System.out.println(s);
//      char[]str=s.toCharArray();  //conver string to char array;
//        String str1;
       String s=sc.next();
       String str1="";
        for(int i=0;i<s.length();i++){
//            System.out.print(str1.charAt(i));
            if(i%2==0 && i>0){
                str1=str1+"x";
                str1=str1+s.charAt(i);

            }
            else
                str1=str1+s.charAt(i);

        }
       System.out.println(str1);



    }
}
