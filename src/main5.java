import java.util.*;
public class main5 {
    public static void main(String[] args) {
        String str="Welcome in java world";
        System.out.println("original String is :"+str);
        String estr=Base64.getEncoder().encodeToString(str.getBytes());
        System.out.println("encoded String "+estr);
    }
}
