//@FunctionalInterface
//interface A {
//    String checkEvenOdd(int a);
//}

public class FunctionInterface {
    public static void main(String[] args) {
        A7 obj = (a) -> {
            if(a%2 == 0)
                return true;
            else
                return false;
        };
        System.out.println(obj.check(3));
    }
}
