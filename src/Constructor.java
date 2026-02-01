public class Constructor {
    int a;
    int b;
    Constructor(int x, int y){
        System.out.println("Constructor called");
        a=x;
        b=y;
    }
    int add(){
       int sum=a+b;
       return sum;
    }
    int mul(){
       int mul=a*b;
       return mul;
    }
    public static void main(String[] args) {
     Constructor obj=new Constructor(4,5);
        System.out.println(obj.add());
        System.out.println(obj.mul());

    }
}
