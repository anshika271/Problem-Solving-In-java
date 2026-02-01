package ArrayPractice.Sorting;
import java.util.*;
public class findSwapedElementInSortedArr {
    public static int[] pr(int[]arr){
       int i=1;
       int x=-1;
       int y=-1;
       int j=arr.length-1;
       while(i<j){
           if(arr[i]<arr[i-1]) {
                x = i - 1;
           }
           if(arr[j-1]>arr[j]){
                y = j ;
           }


           i++;
           j--;
       }
        int temp=arr[x];
        arr[x]=arr[y];
        arr[y]=temp;
       return arr;
    }
    public static void display(int[]arr){
        for(int v:arr){
            System.out.print(v+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int[]output=pr(arr);
        display(output);

    }
}
