package DSAwithJAVA;
import java.util.*;
public class functions {
    public static void printhlo() {
        System.out.println("heloo world !");
    }

    public static int suum(int a, int b) {     //formal parameter   definition
        int c = a + b;
        return c;
    }

    public static int LS(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int multiply(int a, int b) {
        int c = a * b;
        return c;
    }

    public static int factorial(int n) {
        int sum = 1;
        for (int i = 1; i <= n; i++) {
            sum = sum * i;
        }
        return sum;
    }

    public static boolean prime(int a) {
        boolean isprime=true;
        for (int i = 2; i <=a-2; i++) {
            if (a % i == 0)
                isprime=false;
           // break;
    }
        return isprime;

}
public static void isPrimeinRange(int n){
        for(int i=2;i<=n;i++){
            if(prime(i)){
                System.out.println(i);
            }

        }
    System.out.println();
}



    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
     //   int x=sc.nextInt();
     //   int y=sc.nextInt();
    //   int sum= suum(x,y);      //actual parameter -->call
    //   System.out.println(sum);
     //    printhlo();

//        System.out.println("enter the value of n");
//        int a=sc.nextInt();
//        System.out.println("enter the key");
//        int b=sc.nextInt();
//        int[]arr=new int[a];
//        System.out.println("enter element");
//        for(int i=0;i<a;i++){
//           arr[i]=sc.nextInt();
//        }
//       int result= LS(arr, b);
//        if(result!=-1){
//            System.out.println(result);
//        }
//        else
//            System.out.println("item not found");

//int x=sc.nextInt();
//int y=sc.nextInt();
//int res=multiply(2,3);
//        System.out.println(res);
int x=sc.nextInt();
       isPrimeinRange(x);

    }
}

