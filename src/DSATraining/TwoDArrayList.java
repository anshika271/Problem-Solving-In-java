package DSATraining;
import java.util.*;
import java.util.ArrayList;
public class TwoDArrayList {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int m = sc.nextInt();

        //2D array in Arraylist
//        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>(Arrays.asList(
//                new ArrayList<>(Arrays.asList(1, 2, 3)),
//                new ArrayList<>(Arrays.asList(4, 5, 6)),
//                new ArrayList<>(Arrays.asList(7, 8, 9))
//
//        ));
//        System.out.println(matrix);

        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < m; j++) {
                row.add(sc.nextInt());
            }
            matrix.add(row);
        }
        for (ArrayList<Integer> r : matrix) {
            System.out.println(r);
        }






//
//            ArrayList<Integer> rowsum = new ArrayList<>();
//            ArrayList<Integer> rowmin = new ArrayList<>();
//            ArrayList<Integer> rowrowmax = new ArrayList<>();
//            for (ArrayList<Integer> t : matrix) {
//                int min = Collections.min(t);
//                int max = Collections.max(t);
//                int sum = r.stream().mapToInt(Integer::intValue).sum();
//                rowmin.add(min);
//                rowrowmax.add(max);
//                rowsum.add(sum);
//            }
//            System.out.println(rowmin);
//            System.out.println(rowrowmax);
//            System.out.println(rowsum);
//
//        }
    }
}
