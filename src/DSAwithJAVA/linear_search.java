package DSAwithJAVA;

public class linear_search {
    public static int srch(int[]arr,int target){
     for(int i=0;i<=arr.length;i++){
         if(arr[i]==target){
           return i;
         }
         else if(arr[i]<target && arr[i+1]>target){
             return i+1;
         }
         else if(target>arr.length){
             return arr.length;
         }

     }
     return -1;
    }
    public static void main(String[] args) {
     int[]arr={1,3,4,6,65};
     System.out.println(srch(arr,66));
    }
}
