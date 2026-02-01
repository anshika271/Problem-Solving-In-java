package DSATraining;
import java.util.*;
public class PlaindromeAndReverse {
    public static void rev(int n){

        int t=n;
        int rev=0;
        while(n>0){
            int rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        if(rev==t){
            System.out.println(t);
        }
        else{
            int q=t+rev;
                rev(q);

        }

    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        rev(n);
    }
}
