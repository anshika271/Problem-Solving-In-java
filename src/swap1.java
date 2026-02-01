import java.util.Scanner;
public class swap1 {
     static void swap(int a,int b){
        a=a+b;
        b=a-b;
        a=a-b;
         System.out.println("a="+a);
         System.out.println("b="+b);
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter first number :");
        int a=sc.nextInt();
        System.out.println("enter second number :");
        int b= sc.nextInt();
        swap(a,b);
//        System.out.println("a="+a);
//        System.out.println("b="+b);

    }
}
