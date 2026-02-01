package DSATraining;
import java.util.*;
//public class fn1 {
//    public static int add(int n){
//        int sum=0;
//       while(n>0){
//           int a=n%10;
//           sum=sum+a;
//           n=n/10;
//       }
//       return sum;
//    }
//    public static void main(String[] args) {
//      Scanner sc=new Scanner(System.in);
//      int a=sc.nextInt();
//        System.out.println(add(a));
//    }
//}
public class fn1 {
    public static int add(int n) {
        int sum = 0;

        while (n > 0) {
            int c = n % 10;
            sum = sum + c;
            n = n / 10;
        }

return sum;
    }




    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        //int d=b*add(a);
        int d=a*b;
       while(d>=10){
           d=add(d);
       }
        System.out.println(d);
    }
}



