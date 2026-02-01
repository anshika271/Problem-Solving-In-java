class Even1 extends Thread {
    public void run() {
        for (int i = 0; i <= 20; i+=2) {
           // if (i % 2 == 0) {
                System.out.println("Even: " + i);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        }
    }


class Odd extends Thread {
    public void run() {
        for (int i = 1; i < 20; i+=2) {
                System.out.println("Odd: " + i);
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        }
    }

public class Even {
    public static void main(String[] args) {
        Even1 evenThread = new Even1();
        Odd oddThread = new Odd();

        evenThread.start();
        oddThread.start();
    }
}
