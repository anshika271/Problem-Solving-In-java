import java.util.*;
public class jackedAray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of row");
        int row=sc.nextInt();
        int[][] arr=new int[row][];
        for(int i=0;i<arr.length;i++) {
            System.out.println("enter column size" + (i + 1) + "row");

            int c = sc.nextInt();
            arr[i] = new int[c];
        }
        System.out.println("enter the elements of array");
      for(int i=0;i<arr.length;i++){
          for(int j=0;j<arr[i].length;j++){
              arr[i][j]=sc.nextInt();
          }
      }
        for(int i=0;i<arr.length;i++) {
            for (int j = 0; j < arr[i].length; j++) {
                 System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
