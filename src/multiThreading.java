class A extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("This is Thread A with i = " + i);
        }
    }
}

class D extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("This is Thread B with i = " + i);
        }
    }
}

class C extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("This is Thread C with i = " + i);
        }
    }
}

public class multiThreading {
    public static void main(String[] args) {
        A a = new A();
        D b = new D();
        C c = new C();

        a.start();
        b.start();
        c.start();
    }
}



