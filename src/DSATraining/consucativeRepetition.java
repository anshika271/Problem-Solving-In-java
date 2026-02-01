package DSATraining;
import java.util.*;
public class consucativeRepetition {
    public static void res(String[]str,int n){

        for(int i=0;i<str.length;i++){
            String s="";
            s=s+str[i].charAt(0);
            for(int j=1;j<str[i].length();j++){
                if(str[i].charAt(j)!=str[i].charAt(j-1)) {
                    s = s + str[i].charAt(j);
                }
            }
            str[i]=s;

        }

        

    }
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      String[]str=new String[n];
      sc.nextLine();
      for(int i=0;i<str.length;i++){
          str[i]=sc.nextLine();
      }
       res(str,n);
      for(int i=0;i<str.length;i++){
          System.out.println(str[i]);
      }
    }
}
