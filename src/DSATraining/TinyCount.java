package DSATraining;
import java.util.*;
public class TinyCount {
    public static void ma(int n,int[]arr) {

        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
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
       ma(n,arr);
    }

}
