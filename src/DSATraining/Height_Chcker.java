package DSATraining;
import java.util.*;
public class Height_Chcker {
    public static void HC(int[]arr){

//        int[]arr2=Arrays.copyOf(arr,arr.length);
//
//        Arrays.sort(arr);
//
//        int count=0;
//      for(int i=0;i<arr.length;i++){
//           if(arr[i]!=arr2[i]){
//               count++;
//           }
//       }
        int count=0;
      for(int i=0;i<arr.length-1;i++){
          if(arr[i]<=arr[i+1]){
              continue;
          }
          else{
              int temp=arr[i];
              arr[i]=arr[i+1];
              arr[i+1]=temp;
              count++;
          }
      }
        System.out.println(count);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int k=sc.nextInt();
        int[]arr=new int[k];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        HC(arr);
    }
}
