package DSATraining;
import java.util.*;
public class removeduplicate {
    public static ArrayList<Integer> pm(int[]ar,int n){
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<ar.length;i++){
            int tr=ar[i];
if(!list.contains(tr)){
    list.add(ar[i]);
}
        }
        return list;
    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int[]arr=new int[n];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();
}
        System.out.println(pm(arr,n));
    }
}
