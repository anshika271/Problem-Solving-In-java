package DSATraining;
import java.util.*;
public class stringCode {
    public static void dc(String s1,String s2){
        String c="";
      int n1=s1.length();
      int n2=s2.length();
      int i=0;
      int j=0;
      while(i<n1 && j<n2){
         if(Character.isDigit(s1.charAt(i)) && Character.isDigit(s2.charAt(j))){
             c=c+s1.charAt(i);
             c=c+s2.charAt(j);
             i++;
             j++;
         }
         else{
             if(!Character.isDigit(s1.charAt(i)) && Character.isDigit(s2.charAt(j))) {
                 i++;
             }
             else if(Character.isDigit(s1.charAt(i)) && !Character.isDigit(s2.charAt(j))){
                 j++;
             }
             else{
                 i++;
                 j++;
             }
         }

      }
      System.out.println(c);
    }
    public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      String s1=sc.nextLine();
      String s2=sc.nextLine();
      dc(s1,s2);
    }
}
