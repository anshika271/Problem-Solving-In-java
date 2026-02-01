package ArrayPractice.Sorting;
import java.util.*;
public class counting_sort {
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
        int k=0;
        for(int i=0;i<count.length;i++){
           for(int j=0;j<count[i];j++){
               arr[k++]=i;
           }
        }
        return arr;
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
sorting(arr);
display(arr);
    }
}
