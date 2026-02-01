import java.util.*;
public class stringCommon {
    public static String pm(String[]str) {
        String strr = str[0];
        for (int i = 1; i < str.length; i++) {
            int j = 0;
            while (j < strr.length() && j < str[i].length() && strr.charAt(j) == str[i].charAt(j)) {
                j++;
            }
          strr =  strr.substring(0,j);
        }


        return strr;
    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
String[]str=new String[n];
for(int i=0;i<str.length;i++){
    str[i]=sc.next();
}
        System.out.println(pm(str));
    }}
