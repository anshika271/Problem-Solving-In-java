package DSATraining.Hashing;
import java.util.*;
public class hashMap1 {
    public static void main(String[] args) {
        //create
        HashMap<String, Integer> hm = new HashMap<>();
        //insert
        hm.put("India", 100);
        hm.put("China",150);
        hm.put("US",50);
        hm.put("Nepal",20);
        System.out.println(hm);
        // Get-O(1)
        int pol=hm.get("India");
        System.out.println(pol);
        System.out.println(hm.get("Indonesia"));
        //ContainsKey -O(1)
        System.out.println(hm.containsKey("India"));
        System.out.println(hm.containsKey("indonesia"));
        //remove
        System.out.println(hm.remove("China"));
        System.out.println(hm);
        // iterate
        Set<String>keys=hm.keySet();
        System.out.println(keys);
        for(String k:keys){
            System.out.println("key="+k+",value "+hm.get(k));
        }




    }
}
