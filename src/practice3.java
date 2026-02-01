import java.util.*;
public class practice3 {
    public static int pm(int n,int[]arr){
        int count=1;
int i=0;
int k=arr.length;
       Arrays.sort(arr);
        while(i<n-1){
            int temp=arr[i];
            if(temp==arr[i+1]){
                i++;
            }
            else{
                temp=arr[i+1];
                count++;
                i++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(pm(n,arr));
    }
}
