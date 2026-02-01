package DSATraining;
import java.util.*;
public class theLastWord {
    public static int word(String s){
        int count=0;
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            if(Character.isLetter(ch)){
                count++;
            }
            else if(!Character.isLetterOrDigit(ch)){
                if(count>0){
                    break;
                }
                else{
                    continue;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(word(s));
    }
}
