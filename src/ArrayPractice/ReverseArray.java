package ArrayPractice;

//public class ReverseArray {
//static int[] Reverse(int[]arr){
//    int n=arr.length;
//    int[] ar=new int[n];
//   // int i=n-1;
//    int j=0;
//    for(int i=n-1;i>=0;i--){
//       ar[j++]=arr[i];
//    }
//    return ar;
//}
//
//    public static void main(String[] args) {
//       int[]arr={1,2,3,4,5};
//       int[] ar=Reverse(arr);
//       for(int i=0;i<ar.length;i++) {
//           System.out.print(ar[i]+ " ");
//       }
//    }
//}

public class ReverseArray{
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
    public static void main(String[] args) {
int[]ar={1,2,3,4,5};
reverse(ar);
for(int i=0;i<ar.length;i++) {
    System.out.print(ar[i]+" ");
}
    }
}