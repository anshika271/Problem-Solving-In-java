import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;
//public class arrayList1 {
//    public static void main(String[] args) {
//        Scanner in=new Scanner(System.in);
//        //syntax
//        ArrayList<Integer> list=new ArrayList<>();
//        for(int i=0;i<5;i++){
//            list.add(in.nextInt());
//        }
//        for(int i=0;i<5;i++){
//            System.out.println(list.get(i)+" ");
//        }
//
//    }
//}
public class arrayList1 {
    public static void main(String[] args) {
        ArrayList<Object>arr=new ArrayList<>();
        arr.add("Anshika");
        arr.add(4.22);
        arr.add(5);
        for(int i=0;i<arr.size();i++){
            System.out.println(arr.get(i));
        }

    }
}
