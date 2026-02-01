package DSATraining;
import java.util.*;
public class palindrome_and_reverse {
    public static void par(String str){
        char[]arr=str.toCharArray();
        int mid=arr.length/2;
       int i=0;
       int j=mid-1;
       while(i<j){
           char temp=arr[i];
           arr[i]=arr[j];
           arr[j]=temp;
           i++;
           j--;
       }
//        System.out.println(arr);
       int k=mid;
       int l=arr.length-1;
       while(k<=l){
           char temp=arr[k];
           arr[k]=arr[l];
           arr[l]=temp;
           k++;
           l--;
       }
       System.out.println(arr);
       char[]temp=arr;

       int x=0;
       int y=arr.length-1;
       while(x<y){
           char temp1=arr[i];
           arr[i]=arr[j];
           arr[j]=temp1;
           x++;
           y--;

       }
       if(temp==arr){
           System.out.println("palindrome");
       }
       else{
           System.out.println("Not palindrome");
       }

    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       String s=sc.nextLine();
       par(s);
    }
}
