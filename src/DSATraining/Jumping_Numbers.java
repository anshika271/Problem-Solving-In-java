package DSATraining;
import java.util.*;
public class Jumping_Numbers {
    public static void jump(int n) {
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<=n;i++){
            if(i<=10){
            list.add(i);
            }
        }
        int i=11;
        while(i<=n){
            int temp=i;
            boolean j=true;
            while(temp>=10) {
                int rem = temp % 10;
                temp = temp / 10;
                int x = temp % 10;
                if (Math.abs(rem - x) != 1) {
                    j = false;
                    break;
                }
            }
if(j) {
    list.add(i);

}
            i++;
        }
        System.out.println(list);
    }
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
        jump(a);
    }
}
