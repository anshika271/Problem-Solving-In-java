package PrefixArray;
import java.util.*;
public class prefixArr {
    static void printArray(int[] arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
    static int[] sumOfPrefixArray(int[]arr){
        int n=arr.length;
       // int[] pref=new int[n];
       // pref[0]=arr[0];
        for(int i=1;i<n;i++){
              arr[i]=arr[i-1]+arr[i];
        }
        return arr;
    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int x=sc.nextInt();
        int[]arr=new int[x];
        System.out.print("enter elements of array:");
        for(int i=0;i<x;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("input Array are:"+" ");
        printArray(arr);
        System.out.print("prefix sum array are :");
        int[]presum=sumOfPrefixArray(arr);
        printArray(presum);
    }
}
