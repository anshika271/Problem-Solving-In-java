import java.util.*;
public class mod3 {
    public static int pp(int k,int n){
        int i=k;
        int count=0;
        while(i<=n){
           if(i%3==0){
               if(i<10 && i%2==0){
                   count++;
               }
               else{
                   int temp=i;
                   int sum=0;
                   while(temp>0){
                       int rem=temp%10;
                       sum=sum+rem;
                       temp=temp/10;
                   }
                   if(sum%2==0){
                       count++;
                   }
               }
           }
           i++;
        }
        return count;
    }
    public static int sump(int n){
        int temp =n;
        int sum=0;
        while(temp>0){
          int rem=temp%10;
          sum=sum+rem;
          temp=temp/10;
        }
        return sum;
    }
    public static int summ(int n,int k){
        int temp=n*k;
       while(temp>10){
           temp=sump(temp);
       }
return temp;
    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int k=sc.nextInt();
int n=sc.nextInt();
        System.out.println(summ(k,n));
    }
}
