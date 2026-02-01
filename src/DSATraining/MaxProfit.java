package DSATraining;
import java.util.*;
import java.util.ArrayList;
public class MaxProfit{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer>arr=new ArrayList<>();
        int x=sc.nextInt();
        for(int i=0;i<x;i++){
           arr.add(sc.nextInt());
        }
        System.out.println(arr);
        int minPrice=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0;i<x;i++){
            if(arr.get(i)<minPrice) {


                minPrice=arr.get(i);
            }

                int profit=arr.get(i)-minPrice;
                if(maxProfit<profit){
                    maxProfit=profit;
                }
            }

        System.out.println(maxProfit);
    }
}