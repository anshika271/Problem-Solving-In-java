package DSAwithJAVA;
import java.util.*;
public class BubbleSorting {
    public static void BubbleSort(int[]arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void printArr(int[]arr1){

        for(int i=0;i<arr1.length;i++){
            System.out.println(arr1[i]+" ");
        }
        System.out.println();

    }

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int x=sc.nextInt();
      int[]arr=new int[x];
      for(int i=0;i<x;i++){
          arr[i]=sc.nextInt();
      }
        BubbleSort(arr);
      printArr(arr);

    }
}
