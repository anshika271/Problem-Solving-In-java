
class X implements Runnable {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread X with i: " + i);
        }
    }
}



public class main {
    public static void main(String[] args) {
        X obj = new X();
        Thread t1 = new Thread(obj);
        t1.start();
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }
    }
}
