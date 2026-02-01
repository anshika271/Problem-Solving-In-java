
//    interface X {
//        final static int a = 21;
//        final static int b = 40;
//
//        public void display(int a,int b);
//    }
//
//    interface Y {
//        final static int a = 30;
//        final static int c = 50;
//
//        public void display(int a, int c);
//    }
//
//    interface Z {
//        final static int a = 1;
//        final static int d = 41;
//
//        public void display(int a,int d);
//    }
//    class D implements X,Y,Z {
//        public void display(int a, int b) {
//            System.out.println("value of a " + a + "value of b " + b);
//        }
//    }
//    public class multilevel {
//
//        public static void main(String[] args) {
//            D obj = new D();
//            obj.display(X.a, X.b);
//            obj.display(Y.a, Y.c);
//            obj.display(Z.a, Z.d);
//        }
//    }
