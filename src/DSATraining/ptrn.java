package DSATraining;
import java.util.*;
public class ptrn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {2, 6, 1, 3, 9};
        int[] arr1 = {5, 1, 8, 7, 0, 4, 12};
//        for(int i=1;i<=3;i++){
//            for(int j=1;j<=2;j++){
//                System.out.println(i+" "+j);
//            }
//            System.out.println();
//        }
        int k = 0;
       // int[] arr2 = new int[arr1.length];
        for (int i = 0; i < arr1.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr1[i] < arr[j]) {
                    count++;
                }
            }
            System.out.println(count);
//            arr2[k]=count;
//            k=k+1;
//        }
//        for(int i=0;i<arr2.length;i++)
//        {
//            System.out.println(arr2[i]);
//        }
        }
    }
}
