package DSATraining.Hashing;
import java.util.*;
public class hashset2 {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();
        set.add(3);
        set.add(7);
        set.add(8);
        set.add(12);
        set.add(13);
        set.add(3);// duplicate->ignore
        System.out.println(set);
        System.out.println(set.size());
        set.remove(3);
        System.out.println(set.contains(13));
//        System.out.println(set);
        for(int y:set){
            if(y%2==0){
                System.out.println(y);
            }
        }
    }
}
