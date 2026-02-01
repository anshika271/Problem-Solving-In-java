package DSATraining;
import java.util.*;
public class printArm {
    public static int order(int n){
        int count=0;
        while(n>0){
            n=n/10;
            count++;
        }
        return count;
    }
    public static boolean armstr(int a){
        int b=a;
        int sum=0;
        int dig=order(a);
        while(a>0){
            int n=a%10;
            sum=sum+(int)Math.pow(n,dig);
            a=a/10;
        }
        if(sum==b){
            return true;
        }
        return false;
    }

    public static void b(int a,int b) {
        for (int i = a; i <= b; i++) {
            if (armstr(i)) {
                System.out.println(i);
            }

        }
    }
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      int b=sc.nextInt();
        b(a,b);

    }
}
