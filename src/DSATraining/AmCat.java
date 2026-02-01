package DSATraining;
import java.util.*;
public class AmCat {
    public static void main(String[] args) {
        int[]arr={34,345,67,89,789};
        int[]result=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            int sum=0;
            int n=arr[i];
            while(n>0){
                int avg=n%10;
                sum=sum+avg;
                n=n/10;
            }
            result[i]=sum;
        }
        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }
    }
}
