package ArrayPractice;

public class RotationofArrayAtKthPosition {
    static void reverse(int[]ar){

            int n=ar.length;
            int i=0;
            int j=n-1;
            while(i<j){
                int temp=ar[i];
                ar[i]=ar[j];
                ar[j]=temp;
                i++;
                j--;
        }
    }
    static void Rotation(int[]arr,int k){
        int n=arr.length;
       // for(int i=0;)



    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        Rotation(arr,1);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }

    }
}
