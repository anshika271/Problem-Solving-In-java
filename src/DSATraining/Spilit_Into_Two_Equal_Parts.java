package DSATraining;
import java.util.*;
import java.util.ArrayList;
import java.util.Collections;

public class Spilit_Into_Two_Equal_Parts {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(2,4,1,3,5,9,7,6));
       // ArrayList<Integer>list2=new ArrayList<>();
//List<Integer>list1=list.subList(0,list.size()/2);
//List<Integer>list2=list.subList(list.size()/2,list.size());
//        System.out.println(list1);
//        System.out.println(list2);
int min=Collections.min(list);
int minInd=list.indexOf(min);

int max=Collections.max(list);
        int maxind=list.indexOf(max);
        List<Integer>list1=list.subList(0,minInd);
List<Integer>list2=list.subList(minInd,maxind);
List<Integer>list3=list.subList(maxind,list.size());
        System.out.println(list1);
        System.out.println(list2);
        System.out.println(list3);

    }
}
