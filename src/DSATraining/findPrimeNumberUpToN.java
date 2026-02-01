package DSATraining;
import java.util.*;
public class findPrimeNumberUpToN {
    public static void printPrime(int n){
        int count=0;
        int num=2;
int previous=-1;
        while(count<n){
            boolean isPrime=true;
            for(int i=2;i<=num/2;i++){
                if(num%i==0){
                    isPrime=false;
                    break;
                }
            }
            if(isPrime) {
                count++;

                if (previous == -1) {
                    System.out.print(num + " ");
                    previous = num;
                } else {
                    System.out.print(num + " ");
                    System.out.print(previous * num + " ");
                    previous = -1;
                }
            }

            num++;
        }
//        if(previous!=-1){
//            System.out.print(previous+" ");
//        }

    }
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      printPrime(n);
    }
}
