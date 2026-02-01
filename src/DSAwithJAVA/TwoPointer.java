package DSAwithJAVA;

import java.util.Arrays;

public class TwoPointer {
    public static void zeroesones(int[]arr){
       int i=0;
       int j=arr.length-1;
       while(i<j){
           if(arr[i]==1 && arr[j]==0){
               int temp=arr[i];
               arr[i]=arr[j];
               arr[j]=temp;
               i++;
               j--;
           }
           if(arr[i]==0){
               i++;
           }
           if(arr[j]==1){
               j--;
           }

       }
//        System.out.println(Arrays.toString(arr));

    }
    public static void print(int[]arrr){
        for(int i=0;i< arrr.length;i++){
            System.out.print(arrr[i]+" ");
        }
    }
    public static void main(String[] args) {
      int[]arr={1,0,0,1,0,1,1,0,0};
         zeroesones(arr);
         print(arr);
    }
}
