 import java.util.*;
public class practice1 {
    public static void pm(int n) {
        int j = 0;
        int num = 2;
        int prev = -1;

        while (j < n) {
            boolean isPrime = true;
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;

                }

            }
            if (isPrime) {

                if (prev == -1) {

                    System.out.println(num + " ");
                    prev = num;
                    j++;

                } else {
                    System.out.println(num + " ");
                    j++;
                    if (j < n) {
                        System.out.println(prev * num + " ");
                        j++;
                    }
                    prev = -1;

                }



            }
            num++;
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       pm(n);
    }
}
