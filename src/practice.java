import java.util.*;
public class practice {
public static void pm(int[]arr,int n){

for(int i=0;i<arr.length;i++){
    int x=arr[i];
    int sum=0;
    while(x>0){
        int rem=x%10;
        sum=sum+rem;
        x=x/10;
    }
    System.out.println(sum);

}

}

    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int[]arr=new int[n];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();
}
        pm(arr,n);
    }
}
