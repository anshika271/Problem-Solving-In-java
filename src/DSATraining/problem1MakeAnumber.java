package DSATraining;
import java.util.*;
public class problem1MakeAnumber {
    public static void pnt(String str,int m){
//        String c="";
//        for(int i=0;i<str.length();i++){
//            if(Character.isDigit(str.charAt(i))){
//               c=c+str.charAt(i);
//            }
//        }
//        System.out.println(c);
        String s="";
      for(int i=0;i<str.length();i++){
          if(Character.isDigit(str.charAt(i))){
              s=s+str.charAt(i);
          }
      }
      int p=Integer.parseInt(s);
      int sum=0;
      while(p>0){
         int rem=p%10;
         sum=sum+rem;
         p=p/10;
      }
      String c="";
      for(int i=0;i<str.length();i++){
          if(sum<m){
             if(!Character.isLetterOrDigit(str.charAt(i))) {
                 c = c + str.charAt(i);

             }
          }
          else{
             if(Character.isAlphabetic(str.charAt(i))){
                 c=c+(str.charAt(i));

             }

          }
      }
        System.out.println(c.toUpperCase());


    }
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
//      String s=sc.nextLine();
//     pnt(s);
       String s=sc.nextLine();
       int m=sc.nextInt();
       pnt(s,m);
    }
}
