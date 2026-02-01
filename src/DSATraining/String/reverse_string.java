package DSATraining.String;
import java.util.*;
public class reverse_string {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int n=sc.nextInt();
        sc.nextLine();
        String s=sc.nextLine();
       StringBuilder str=new StringBuilder();
       for(int i=0;i<x;i=i+x){
           String ch=s.substring(i,i+n);
           if(i%2==0){
               str.append(ch);
           }
           else{
               str.append(new StringBuilder(ch).reverse());
           }
       }
        System.out.println(str.toString());

    }
}
