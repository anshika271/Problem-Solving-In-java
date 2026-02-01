package DSATraining;

public class Maximum_Subarray_Sum {
    public static void main(String[] args) {

       int[]arr={8,-1,3,4,-3,2,1};
        int[]res=new int[arr.length];
        int max=0;
       for(int i=0;i<arr.length;i++){
           int sum=0;
           for(int j=i;j<arr.length;j++){
               sum=sum+arr[j];
               if(sum>max){
                   max=sum;
               }

           }

       }
        System.out.println(max);

       }
    }

