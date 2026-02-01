package DSATraining;

import java.util.*;

public class ReArrarnge_Array {
    public static int[] ra(int[]arr){
        int[]prr=new int[arr.length];
        Arrays.sort(arr);
       int k=0;
        int i=0;
        int n=arr.length;
        int j=n-1;
        while(i<j){
            prr[k]=arr[i];
            k++;

            prr[k]=arr[j];
            k++;
            i++;
            j--;

//            System.out.print(arr[i]+" ");
//            System.out.print(arr[j]+" ");
//            i++;
//            j--;

        }
       return prr;

    }
    public static void print(int[]arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int[]arr=new int[x];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        ra(arr);
       print(arr);
    }

}
