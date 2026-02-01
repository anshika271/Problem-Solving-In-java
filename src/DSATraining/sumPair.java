package DSATraining;
import java.util.*;
public class sumPair {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[]arr=new int[n];
        int count=0;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){

            for(int j=i+1;j<arr.length;j++){
               int sum=arr[i]+arr[j];
                if(sum==k){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
