import java.util.*;
public class insertionInArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[]arr=new int[n+1];
        for(int i=0
            ;i<n;i++){
            arr[i]=sc.nextInt();
        }

        for(int val:arr){
            System.out.print(val+" ");
        }
        System.out.println();

        for(int i=arr.length-1;i>=k;i--){
           arr[i]=arr[i-1];


        }
        arr[k]=100;

        for(int val:arr){
            System.out.print(val+" ");
        }



    }
}
