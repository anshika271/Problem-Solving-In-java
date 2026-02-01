package DSATraining.String;
import java.util.*;
public class Find_ASCII_Value {
    public static int findAscii(char c){
        int ascii=(int)c;
        return ascii;
    }
    public static void findasciiArray(String arr) {
        for (int i = 0; i < arr.length(); i++) {
            int ascci = (int) arr.charAt(i);
            if(ascci%2==0){
                System.out.println(arr.charAt(i)+" " +ascci);
            }
        }

    }
    public static void main(String[] args) {
       String s="anshika";
       findasciiArray(s);
    }
}
