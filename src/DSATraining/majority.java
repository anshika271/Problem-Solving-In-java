package DSATraining;
import java.util.*;
public class majority {
    public static void mjr(int[]arr){
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        int[]arr1=new int[max+1];
        for(int i=0;i<arr.length;i++){
            arr1[arr[i]]++;
        }
int mrg=-1;
        int max1=0;
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]>max1){
                max1=arr1[i];
                 mrg=i;
            }

        }
        if(max1>arr.length/2){
            System.out.println(mrg);
        }
        else{
            System.out.println("NO");
        }



    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();

        int[]arr=new int[x];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
         mjr(arr);
    }
}
