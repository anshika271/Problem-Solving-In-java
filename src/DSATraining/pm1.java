package DSATraining;
import java.util.*;
public class pm1 {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     int x=sc.nextInt();
     while(x>0){
         System.out.println("enter group number");
         int n=sc.nextInt();

         int[]arr=new int[n];
         for(int i=0;i<n;i++){
             arr[i]=sc.nextInt();
         }
         int max=0;
         for(int i=0;i<n;i++){
             if(max<arr[i]){
                  max=arr[i];
             }
         }
         System.out.println("Maximum marks"+max);
         int min=arr[0];
         for(int i=0;i<n;i++){
           if(min>arr[i]){
               min=arr[i];
           }
         }
         System.out.println("minimum marks"+min);
         int sum=0;
         for(int i=0;i<n;i++){
             sum=sum+arr[i];
         }
         System.out.println("Total makrks:"+sum);
         float avg=sum/2;
         System.out.println("Average marks"+avg);
         }
    }
}
