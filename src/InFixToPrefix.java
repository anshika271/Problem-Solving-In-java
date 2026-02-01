import java.util.*;
public class InFixToPrefix {
    public static String infixToPrefix(String str){
        String st="";
        for(int i=0;i<str.length();i++){
            if(!Character.isAlphabetic(str.charAt(i))){
                st=st+str.charAt(i);
            }
        }
        for(int i=0;i<str.length();i++){
            if(Character.isAlphabetic(str.charAt(i))){
                st=st+str.charAt(i);
            }
        }
        return st;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println(infixToPrefix(str));
    }
}
