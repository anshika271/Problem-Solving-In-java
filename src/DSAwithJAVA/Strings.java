package DSAwithJAVA;

public class Strings {
    public static String convertUpperCase(String s){
        StringBuilder sb=new StringBuilder("");
        char ch=Character.toUpperCase(s.charAt(0));
        sb.append(ch);
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==' ' && i<s.length()-1){
                sb.append(s.charAt(i));
                i++;
                sb.append(Character.toUpperCase(s.charAt(i)));
            }
            else{
                sb.append(s.charAt(i));
            }

        }
        return sb.toString();
    }
    public static void main(String[] args) {
//String[]Fruits={"apple","mango","banana"};
//String Largest=Fruits[0];
//for(int i=0;i<Fruits.length;i++){
//    if(Largest.compareTo(Fruits[i])<0)
//        Largest=Fruits[i];
//}
//        System.out.println(Largest);
//    }

String str="hii i am anshika Mishra !!";
System.out.println(convertUpperCase(str));
    }
}
