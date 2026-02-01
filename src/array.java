  //import java.util.*;
//public class array {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter the size of array :");
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        System.out.println("enter element of array");
//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//        boolean is41 = true;
//        for (int i = 0; i < n; i++) {
//            if(arr[i]!=1 || arr[i]!=4)
//                is41=false;
//            break;
//        }
//        if(is41){
//            System.out.println("true");
//        }
//        else{
//            System.out.println("false");
//        }
//    }
//}

//  import java.util.*;
//
//  public class array{
//    public static void main(String[] args){
//        Scanner sc=new Scanner(System.in);
//       // String[] arr =new String[5];
//        int[] arr=new int[5];
//        for(int i=0;i<arr.length;i++){
//            arr[i]=sc.nextInt();
//        }
////        for(int i=0;i<arr.length;i++){
//            System.out.println(Arrays.toString(arr));
//       // }
//
//    }
//  }

  import java.util.*;
public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] arr=new int[3][3];
        for(int i=0;i<arr.length;i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
            for(int i=0;i<arr.length;i++){
                System.out.println(Arrays.toString(arr[i]));
            }
        }

    }

