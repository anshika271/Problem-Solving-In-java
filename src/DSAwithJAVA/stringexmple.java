package DSAwithJAVA;
import java.util.*;
import java.util.Scanner;

public class stringexmple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("n");
        int n=sc.nextInt();
        //int sum=0;
        for(int i=0;i<n;i++){
            int sum=0;
            System.out.println("enter x");
            int x=sc.nextInt();
            int[]arr=new int[x];
            for(int j=0;j<x;j++){
               arr[j]=sc.nextInt();
               sum=sum+arr[j];
            }
            System.out.println(sum);
        }
        System.out.println();

    }
}
