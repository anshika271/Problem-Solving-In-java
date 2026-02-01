import java.util.*;
public class rng {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      int x=3;
        int[]arr={5,3,2};


int count=0;

for(int i=0;i<arr.length-1;i++){
    if(arr[i]<=arr[i+1]){
        continue;
    }
    else{
        count=count+1;
        int temp=arr[i];
        arr[i]=arr[i+1];
        arr[i+1]=temp;

    }

}
        System.out.println(count);


    }
}
