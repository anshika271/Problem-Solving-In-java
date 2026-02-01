package DSATraining;
import java.util.*;
public class InsertionSort {
    public static void main(String[] args) {
     int[]arr={9,6,5,0,8,2,7,1,3};
     for(int i=2;i<arr.length; i++){
         int temp=arr[i];
         int j=i-1;
         while(j>0 && arr[j]>temp) {
             arr[i + 1] = arr[j];
             j = j - 1;

         }
         arr[j+1]=temp;

     }
     for(int i=0;i<arr.length;i++){
         System.out.println(arr[i]);
     }
    }
}
