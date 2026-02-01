//class MyThread extends Thread {
//    private String name;
//
//    public MyThread(String name) {
//        this.name = name;
//    }
//
//    @Override
//    public void run() {
//        System.out.println("Thread: " + name + ", Priority: " + this.getPriority());
//    }
//}
//
//public class ss {
//    public static void main(String[] args) {
//        // Creating three threads
//        MyThread t1 = new MyThread("Thread-1");
//        MyThread t2 = new MyThread("Thread-2");
//        MyThread t3 = new MyThread("Thread-3");
//
//        // Setting priorities using Thread class constants
//        t1.setPriority(Thread.MIN_PRIORITY);  // 1
//        t2.setPriority(Thread.NORM_PRIORITY); // 5
//        t3.setPriority(Thread.MAX_PRIORITY);  // 10
//
//        // Starting threads
//        t1.start();
//        t2.start();
//        t3.start();
//    }
//}
//

class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String args[]) {
        Thread t = new Thread(new MyRunnable());
        t.start();
    }
}
