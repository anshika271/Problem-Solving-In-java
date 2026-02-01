import java.util.*;
public class MissingNumber {
    public static int pss(int[]arr,int n){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        int sum1=0;
        for(int i=0;i<=n;i++){
           sum1=sum1+i;
        }
        int res=sum1-sum;
        return res;
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int[]arr=new int[n];
       for(int i=0;i<arr.length;i++){
           arr[i]=sc.nextInt();
       }
        System.out.println(pss(arr,n));
    }
}
