package DSATraining;
import java.util.*;
import java.util.ArrayList;
public class ReverseArrayList {
    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//       ArrayList<Integer>arr=new ArrayList<>();
//       int n=sc.nextInt();
//       for(int i=0;i<n;i++){
//         arr.add(sc.nextInt());
//
//       }
//        System.out.println(arr);
//       Collections.reverse(arr);
//        System.out.println(arr);
//        System.out.println(Collections.min(arr));
//        System.out.println( Collections.max(arr));
//        System.out.println( Collections.frequency(arr,1));
            Scanner sc=new Scanner(System.in);
            ArrayList<Integer>list=new ArrayList<>();
//            int x=sc.nextInt();
//            int[]arr=new int[x];
//            for(int i=0;i<x;i++){
//                arr[i]=sc.nextInt();
//            }
//            int[]arr1=new int[x];
//            for(int i=0;i<arr.length;i++){
//              arr1[i]=arr[x-1-i];
//            }
//        for(int i=0;i<arr1.length;i++){
//            System.out.println(arr1[i]);
//        }


//        int x=sc.nextInt();
//        for(int i=0;i<x;i++){
//            list.add(sc.nextInt());
//        }
//        System.out.println(list);
//        for(int i=list.size()-1;i>=0;i--){
//            System.out.println(list.get(i));
//        }
        ArrayList<Integer>list1=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12));
        int x=sc.nextInt();
        for(int i=0;i<list1.size()-1;i=i+2*x){
            for(int j=i;j<i+x;j++)
            {
               Collections.swap(list1,j,j+x);

            }
        }

        System.out.println(list1);
       System.out.println(Collections.frequency(list1,1));


    }
}
