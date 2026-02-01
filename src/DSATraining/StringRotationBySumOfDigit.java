package DSATraining;
import java.util.*;
public class StringRotationBySumOfDigit {
    public static void pnt(String str1,String str2){
        int n=str1.length();
        int m=str2.length();
       int j=0;
       int k=0;
       String s="";
       String g="";
       for(int i=0;i<str1.length();i++){
           if(Character.isDigit(str1.charAt(i))){
               s=s+str1.charAt(i);
           }
       }
       int n1=Integer.parseInt(s);
        for(int i=0;i<str2.length();i++){
            if(Character.isDigit(str2.charAt(i))){
                g=g+str2.charAt(i);
            }
        }
        String neww="";
        String neww1="";
        for(int i=0;i<str1.length();i++){
            if(!Character.isDigit(str1.charAt(i))){
                neww=neww+str1.charAt(i);
            }
        }
        for(int i=0;i<str2.length();i++){
            if(!Character.isDigit(str2.charAt(i))){
                neww1=neww1+str2.charAt(i);
            }
        }
        int n2=Integer.parseInt(g);
        int sum=n1+n2;
        System.out.println(sum);
        int sqr=sum*sum;
        int r1=sqr%n;
        int r2=sqr%m;
        if(sqr%2!=0){
            String p=neww.substring(r1)+neww.substring(0,r1);
            String q=neww1.substring(r2)+neww1.substring(0,r2);
            System.out.println(p+" "+q);
        }
        else{
            String x=neww.substring(n-r1)+neww1.substring(0,n-r1);
            String y=neww.substring(m-r2)+neww1.substring(0,m-r2);
            System.out.println(x+" "+y);
        }





    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
String str1=sc.nextLine();
String str2=sc.nextLine();
pnt(str1,str2);
    }
}
