package DSATraining;
import java.util.*;
public class ranking {
    public static void res(int[]arr,int n){

       for(int i=0;i<arr.length;i++){
           int count=1;
           for(int j=0;j<arr.length;j++){
               if(arr[i]<arr[j]){
                   count++;
               }
           }
           System.out.println(count);
       }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        res(arr,n);
    }
}
