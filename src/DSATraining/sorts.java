package DSATraining;
import java.util.*;

public class sorts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int[] arr = new int[x];
        for (int i = 0; i < x; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int sum = 0;
        for (int i = 5; i < 11 && i<x; i++){
            sum += arr[i];
        }
        System.out.println("Sum = " + sum);

        for (int i = 0; i <5 && i<x; i++) {
            System.out.println(arr[i]);
        }
    }
}
