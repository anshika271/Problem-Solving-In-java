package DSATraining.Set;
import java.util.*;
public class unqueNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Set<Integer>set=new TreeSet<>();
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
           arr[i]=sc.nextInt();
        }

        for(int i=0;i<arr.length;i++){
           set.add(arr[i]);

        }
        System.out.println(set.size());
        System.out.println(set);


    }
}
