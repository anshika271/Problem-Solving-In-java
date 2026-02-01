import java.util.*;
import java.util.ArrayList;

public class PrintPattern {
    public static void main(String[] args) {
ArrayList<Integer> list=new ArrayList<>();
list.add(23);
list.set(0,0);
list.add(24);
list.add(44);
for(int i=0;i<list.size();i++){
    System.out.println(list.get(i));
}
System.out.println(list);
System.out.println(list.get(0));

    }
}