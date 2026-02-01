package DSATraining;
import java.util.*;
import java.util.ArrayList;
public class Basics {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//        String str="Anshika";
//        for(char ch:str.toCharArray()){
//            System.out.println(ch);
//        }
//        String str1="hi i am anshika mishra";
//        String[]stt=str1.split(" ");
//        for(String s:stt){
//            System.out.println(s);
//        }
//        int[]s={1,2,3,4,5};
//        for(int i:s){
//            System.out.println(i);
//        }
        ArrayList<Integer>arr=new ArrayList<>();
        int x=sc.nextInt();
        for(int i=0;i<x;i++){
            arr.add(sc.nextInt());
        }
        int count=0;
        for(int i=0;i<arr.size();i++){
            if(arr.get(i)==1){
                count++;
            }
        }
        arr.remove(count);
        System.out.println(arr);


    }
}
