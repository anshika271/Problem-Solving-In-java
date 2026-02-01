import java.util.*;
public class linearserach {
    public static void ShellSort(int[]arr){
for(int gap=arr.length/2;gap>=1;gap=gap/2){
    for(int i=gap;i<arr.length;i++){
        for(int j=i-gap;j>=0;j=j-gap){
            if(arr[j+gap]<arr[j]){
                int temp=arr[j];
                arr[j]=arr[j+gap];
                arr[j+gap]=temp;
            }
            else
                break;
        }
    }
}
    }
    public static void print(int[]arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int[]arr={23,29,15,19,31,7,9,5,2};
        ShellSort(arr);
        print(arr);

    }
    }

