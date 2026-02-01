package DSATraining;
import java.util.*;
public class Nani_House {
    public static int count(int[]arr){
        Arrays.sort(arr);
       int count=0;
       int sum=0;
       for(int i=0;i<arr.length;i++){
         if(sum+arr[i]<=5000){
             sum=sum+arr[i];
             count++;
          }
       }
       return count;

    }
    public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      int x=sc.nextInt();
      int[]arr=new int[x];
      for(int i=0;i<arr.length;i++){
          arr[i]=sc.nextInt();
      }
        System.out.println(count(arr));
    }
}
