package ArrayPractice;

public class RemoveDuplicate {
    static int[] remove(int[]arr){
        int n=arr.length;
        int[]ar=new int[n];
        for(int i=0;i<n;i++){
            int j=i+1;
            ar[i++]=arr[i];
            if(arr[i]==arr[j]){
                continue;
            }
            i++;
            j++;


        }
        return ar;

    }
    public static void main(String[] args) {
int[] arr={1,2,3,1,4,3,6,6};
int[]ar=remove(arr);
for(int i=0;i<ar.length;i++)
        System.out.println(ar[i]);
    }
}
