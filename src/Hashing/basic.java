package Hashing;

import java.util.HashMap;

public class basic {
    public static void main(String[] args) {
        HashMap<String,Integer>mp=new HashMap<>();
        mp.put("Anshika",21);
        mp.put("Riya",34);
        System.out.println(mp.get("Anshika"));
        System.out.println(mp.get("Riya"));
        mp.put("Anshika",23);
        System.out.println(mp.get("Anshika"));
    }
}
