package DSAwithJAVA;
import java.util.*;
public class LargestNumInArray {
    public static int LargestNum(int[]arr){
        for(int i=0;i<2;i++){
            for(int j=0;j<arr.length-1-i;j++){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
        return arr[arr.length-2];
    }
    public static void printarray(int[]arr){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int x=sc.nextInt();
      int[]arr=new int[x];
      for(int i=0;i<x;i++){
          arr[i]=sc.nextInt();
      }
        System.out.println( LargestNum(arr));
printarray(arr);

    }
}
