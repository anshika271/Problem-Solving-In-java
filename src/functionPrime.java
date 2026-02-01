import java.util.Scanner;

public class functionPrime {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        System.out.println(prime(num));

    }
  public  static boolean prime(int num){
if(num<=1){
    return false;
}

for(int i=2;i<num/2;i++) {
    if (num % i == 0) {
        return false;
    }

}
      return true;



    }
}
