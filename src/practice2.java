import java.util.*;
public class practice2 {
    public static boolean pm(String str,String str2) {
        int n = str.length();
        int n1 = str2.length();

        if (n != n1) {
            return false;
        }
            char[] arr = str.toCharArray();
            char[] arr1 = str2.toCharArray();
            Arrays.sort(arr);
            Arrays.sort(arr1);


        return Arrays.equals(arr,arr1);
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String str2=sc.nextLine();
        System.out.println( pm(str,str2));
    }
}

