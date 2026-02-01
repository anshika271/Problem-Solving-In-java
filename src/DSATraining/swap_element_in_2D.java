package DSATraining;
import java.util.*;
public class swap_element_in_2D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
//        int x=sc.nextInt();

      int[][]arr=new int[n][m];
      for(int i=0;i<n;i++){
          for(int j=0;j<m;j++){
            arr[i][j]= sc.nextInt();
          }
      }
//        for(int i=0;i<n;i++){
//            for(int j=0;j<m;j++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//        for(int i=0;i<n/2;i++){
//            for(int j=0;j<m;j++) {
//                int temp = arr[i][j];
//                arr[i][j] = arr[n - i - 1][j];
//                arr[n - 1 - i][j]=temp;
//            }
//        }
//        for(int i=0;i<n/2;i++){
//            for(int j=0;j<x;j++) {
//                int temp = arr[i][m-x+j];
//                arr[i][m-x+j] = arr[n - i - 1][j];
//                arr[n - i - 1][j]=temp;
//            }
//        }
//        for (int i = 0; i < n-1; i++) {
//            for (int j = 0; j < m-2; j++) {
//                int temp = arr[i][j];
//                arr[i][j] = arr[i+1][j+2];
//                arr[i+1][j+2] = temp;
//            }
//        }
//        for(int i=0;i<n;i++){
//            int max=0;
//            int min=Integer.MAX_VALUE;
//            for(int j=0;j<m;j++){
//              if(arr[i][j]>max){
//                  max=arr[i][j];
//              }
//              if(arr[i][j]<min){
//                  min=arr[i][j];
//              }
//            }
//            int magic=max*max+min*min;
//            System.out.println(magic);
//        }
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }



        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }


    }
}
