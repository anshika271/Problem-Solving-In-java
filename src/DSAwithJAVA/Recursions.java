package DSAwithJAVA;
import java.util.*;
public class Recursions {
//    public static void printrev(int n){
//        if(n==0){
//           // System.out.println(1);
//            return;
//        }
//        printrev(n-1);
//        System.out.println(n);
//       // printrev(n-1);
//    }
//    public static void main(String[] args) {
//      Scanner sc=new Scanner(System.in);
//        System.out.println("enter number");
//        int x=sc.nextInt();
//        printrev(x);

//    }



    //print Factorial
//    public static int calcfact(int n) {
//        if(n==0){
//            //System.out.println(1);
//            return 1;
//        }
//        //int fact=calcfact(n-1);
//        int factn=n*calcfact(n-1);
//        return factn;
//    }
//
//
//        public static void main(String[] args){
//Scanner sc=new Scanner(System.in);
//int x=sc.nextInt();
//            System.out.println(calcfact(x));
//        }



    //sum of natural number
    public static int NaturalSum(int n){
        int sum=0;
      if(n==1) {
          return 1;
      }
      sum=n+NaturalSum(n-1);
      return sum;
    }
    public static int fibn(int n){    //fibpnacci series
        if(n==0||n==1){
            return n;
        }
        int fibnm1=fibn(n-1);
        int fibnm2=fibn(n-2);
        int fibn=fibnm1+fibnm2;
        return fibn;

    }
    public static boolean isSorted(int[]arr,int i){     //Array is sorted or not
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr,i+1);
    }
    public static int FirstOccurance(int[]arr,int i,int key){   // Find First occurance of any number in array
        if(i==arr.length-1){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return FirstOccurance(arr,i+1,key);
    }
    public static int LastOccurance(int[]arr,int key,int i){
        if(i==arr.length){
            return -1;
        }
        int in=LastOccurance(arr,key,i+1);
        if(in!=-1){
            return in;
        }
        if(arr[i]==key){
            return i;
        }
        return in;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int[]arr=new int[x];
       for(int i=0;i<x;i++){
          arr[i]=sc.nextInt();
       }
        System.out.println(LastOccurance(arr,5,0));
    }

}