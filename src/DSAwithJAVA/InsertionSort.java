package DSAwithJAVA;

public class InsertionSort {
    public static void insertionS(int[]arr) {
        for (int i = 1; i < arr.length; i++) {
            int temp = arr[i];
            int j = i - 1;
            // finding out the current position
            while (j >= 0 && arr[j] > temp) {
                arr[j + 1] = arr[j];
                j--;
            }
            //insertion
            arr[j + 1] = temp;
        }
    }
        public static void print(int[]arr){
          for(int i=0;i<arr.length;i++){
              System.out.print(arr[i]+" ");
          }
            System.out.println();

    }
    public static void main(String[] args) {
int[]arr={5,4,1,3,2};
insertionS(arr);
print(arr);
    }
}
