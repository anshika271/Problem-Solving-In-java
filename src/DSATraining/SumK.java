package DSATraining;
import java.util.*;
public class SumK {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int x =5;
       int[]arr={8,-1,3,4,-3,2,1};
       for(int i=0;i<arr.length;i++){
           for(int j=i+1;j<arr.length;j++){
               if(arr[i]+arr[j]==x){
                   System.out.println(arr[i]+" "+arr[j]);
               }
           }
       }
    }
}
