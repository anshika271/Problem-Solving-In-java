package DSATraining;
import java.util.*;
//import java.util.ArrayList;
public class Mark_Unused_element {
    public static ArrayList<Integer> Mark_Unused(int[] arr,int[]arr1){
        ArrayList<Integer>list=new ArrayList<>();
        int i=0;
        int j=0;
        while(i<arr.length && j<arr1.length){
            if(arr[i]!=arr[j]){
                i++;

            }
            else if(arr[i]==arr[j]){
              list.add(arr[i]);
              i++;
             arr1[j]=-1;

            }
        }
        return list;
    }
    public static void main(String[] args) {
int[]arr={1,2,2,3,4};
int[]arr1={2,2,4,5};
System.out.println(Mark_Unused(arr,arr1));
    }
}
