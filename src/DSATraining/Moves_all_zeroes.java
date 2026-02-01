package DSATraining;
import java.util.*;
public class Moves_all_zeroes {
    public static void movs(int a,int[]arr) {
       int n=arr.length;
int j=n-1;
        for (int i = n-1; i>=0; i--) {
            if (arr[i] != 0) {
              arr[j]=arr[i];
              j--;

            }
        }
        while(j>=0){
            arr[j]=0;
            j--;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int a=sc.nextInt();
int[]arr=new int[a];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();
}
movs(a,arr);
    }
}
