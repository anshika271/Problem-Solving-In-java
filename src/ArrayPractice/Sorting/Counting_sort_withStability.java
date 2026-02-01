package ArrayPractice.Sorting;
import java.util.*;
public class Counting_sort_withStability {
    public static int max(int[]arr){
        int mx=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>mx){
                mx=arr[i];
            }
        }
        return mx;
    }
    public static int[] sorting(int[]arr){    // In this code stability is not secure
        int[]count=new int[max(arr) +1];
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++; // 0,1,2,3,4,5,6,7,8-->2,0,2,1,0,2,0,1,1
        }


        int[]output=new int[arr.length];

        for(int i=1;i<count.length;i++){
            count[i]=count[i]+count[i-1];
        }
        for(int i=arr.length-1;i>=0;i--){
               int index=count[arr[i]]-1;
               output[index]=arr[i];
               count[arr[i]]--;
        }
        return output;
    }
    public static void display(int[]arr){
        for(int val:arr){
            System.out.print(val +" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int[]output=sorting(arr);
        display(output);
    }
}
