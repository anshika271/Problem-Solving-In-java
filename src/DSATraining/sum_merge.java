package DSATraining;
import java.util.*;
public class sum_merge {
    public static void sum(int a,int[]arr,int[]arr1){

      int[]crr=new int[2*a];
      for(int i=0;i<arr.length;i++){
          crr[i]=arr[i];

      }
      for(int i=0;i<arr1.length;i++) {
          crr[arr.length + i] = arr1[i];
      }
      Arrays.sort(crr);
      int k=crr.length/2-1;
      int j=crr.length/2;
      int sum=crr[k]+crr[j];
        System.out.println(sum);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int[]arr=new int[a];
        int[]arr1=new int[a];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr1.length;i++){
            arr1[i]=sc.nextInt();
        }
        sum(a,arr,arr1);
    }
}
