package ArrayPractice.Sorting;
import java.util.*;
public class Sort_in_Linear { //when we get any problem,in which we have to sort array in linear order then think about counting sort first if it is applicable

    public static int[] sortInLinear(int[]arr){
       int[]count=new int[3];
       int[]ar=new int[arr.length];
       for(int i=0;i<arr.length;i++){
           count[arr[i]]++;
        }
       int k=0;
       for(int i=0;i<count.length;i++){
           for(int j=0;j<count[i];j++){
               ar[k++]=i;
           }
       }
       return ar;
    }

    public static void display(int[]arr){
        for(int val:arr){
            System.out.print(val+" ");
        }
    }

    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int[]arr=new int[n];
      for(int i=0;i<n;i++){
          arr[i]=sc.nextInt();
      }
      int[]result=sortInLinear(arr);
      display(result);
    }
}
