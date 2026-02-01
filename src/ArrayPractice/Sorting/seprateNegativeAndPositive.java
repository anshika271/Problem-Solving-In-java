package ArrayPractice.Sorting;
import java.util.*;
public class seprateNegativeAndPositive {
    public static int[] pr(int[]arr){
        int[]output=new int[arr.length];
        int k=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                output[k++]=arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=0){
                output[k++]=arr[i];
            }
        }
        return output;
    }
    public static void display(int[]arr){
        for(int v:arr){
            System.out.print(v+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int[]output=pr(arr);
        display(output);
    }
}
