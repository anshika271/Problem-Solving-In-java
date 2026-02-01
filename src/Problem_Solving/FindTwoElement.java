package Problem_Solving;
import java.util.*;
import java.util.ArrayList;

public class FindTwoElement {

    public static ArrayList<Integer>qsn(int[]arr){
       ArrayList<Integer>list=new ArrayList<>();
        int n=arr.length;
        int[]nums=new int[n+1];
        int i=0;
        while(n>i){
            nums[arr[i]]++;
            i++;
        }
        int missing=0;
        int repeated=0;
        int j=1;
        while(j<=n){
            if(nums[j]>1){
                repeated=j;
            }
            else if(nums[j]==0){
                missing=j;
            }
            j++;
        }
        list.add(missing);
        list.add(repeated);
        return list;


    }

    public static void main(String[] args) {
      int[]arr={4, 3, 6, 2, 1, 1};
        System.out.println(qsn(arr));;
    }
}
