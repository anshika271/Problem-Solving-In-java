package DSATraining;
import java.util.*;
public class amcat2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[]arr={15,3,6,9,34,27,0,90};
        int n=arr.length;
        int x=sc.nextInt();
        for(int i=0;i<x-1;i++) {
            for (int j = 0; j < x - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }

            }
        }
            for(int i=x;i<n-1;i++){
                for(int j=x;j<n-1-(i-x);j++){
                    if(arr[j]<arr[j+1]){
                        int temp=arr[j];
                        arr[j]=arr[j+1];
                        arr[j+1]=temp;
                    }

                }

        }
            for(int i=0;i<arr.length;i++){
                System.out.println(arr[i]);
            }
    }
}
