package DSATraining;
import java.util.*;

public class ArrayList1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int x = sc.nextInt();


        List<int[]> groups = new ArrayList<>();
        for (int g = 0; g < x; g++) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            groups.add(arr);
        }


        for (int g = 0; g < groups.size(); g++) {
            int[] arr = groups.get(g);

            int max = arr[0], min = arr[0], sum = 0;
            for (int val : arr) {
                if (val > max) max = val;
                if (val < min) min = val;
                sum += val;
            }
            float avg = (float) sum / arr.length;

            System.out.println(max+ " "+min+" "+sum+" "+avg);
        }
    }
}


