public class swapnumWithoutThirdVariable {
    public static void num(int a,int b){
         a=a+b;
         b=a-b;
         a=a-b;
        System.out.println(a +" "+b);

    }
    public static void main(String[] args) {
        int a=4;
        int b=5;
        num(a,b);
    }
}
