public class ReverseString {
    public static void main(String[] args) {
        String s="aba";
        StringBuilder sb=new StringBuilder(s);
       String reversed= sb.reverse().toString();//.toString();
       // System.out.println(reversed);
          if(s.equals(reversed)){
              System.out.println("palindrome");}
              else
              System.out.println("Not");
}
    }

