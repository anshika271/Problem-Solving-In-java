import java.util.*;
public class PrintHash {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of n :");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int k=0;k<n-1-i;k++){
                System.out.print(" ");
            }
            for(int j=0;j<i+1;j++){
                System.out.print("#");
            }
            System.out.println();
        }
    }
}
