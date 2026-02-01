
//public class SB {
//    public static void main(String[] args) {
//        StringBuilder a=new StringBuilder();
//        for(int i=0;i<26;i++){
//            char ch=(char)('a'+i);
//            System.out.println(ch);
//        }
//        a.deleteCharAt(0);
//        System.out.println(a);
//    }
//}
//
//class Mythread extends Thread{
//    private String name;
//    public Mythread(String name){
//        this.name=name;
//    }
//    public void run(){
//        System.out.println(name+" "+this.getPriority());
//    }
//}
//public class SB{
//    public static void main(String[] args) {
//        Mythread t1=new Mythread("thread-1");
//        Mythread t2=new Mythread("thread-2");
//        Mythread t3=new Mythread("thread-3");
//        t1.setPriority(Thread.MIN_PRIORITY);
//        t2.setPriority(Thread.MAX_PRIORITY);
//        t3.setPriority(Thread.NORM_PRIORITY);
//        t1.start();
//        t2.start();
//        t3.start();
//
//    }
//}

//

//   @FunctionalInterface
//interface  sk{
//    public int square(int a);
//   }
//   public class SB{
//       public static void main(String[] args) {
//
//           sk s=(int a)->{return a*a ;};
//           System.out.println(s.square(10));
//       }
//   }



//class Task1 implements Runnable {
//    public void run() {
//        System.out.println("Thread 1 is running.");
//    }
//}
//
//class Task2 implements Runnable {
//    public void run() {
//        System.out.println("Thread 2 is running.");
//    }
//}
//
//class Task3 implements Runnable {
//    public void run() {
//        System.out.println("Thread 3 is running.");
//    }
//}
//
//public class SB{
//    public static void main(String[] args) {
//        // Create Runnable objects
//        Runnable r1 = new Task1();
//        Runnable r2 = new Task2();
//        Runnable r3 = new Task3();
//
//        // Create Thread objects
//        Thread t1 = new Thread(r1);
//        Thread t2 = new Thread(r2);
//        Thread t3 = new Thread(r3);
//
//        // Start all threads
//        t1.start();
//        t2.start();
//        t3.start();
//    }
//}


import java.io.*;
import java.util.Scanner;

public class SB {
    public static void main(String[] args) {
        System.out.println("---- 1. Command Line Arguments ----");
        if (args.length > 0) {
            System.out.println("Command Line Argument: " + args[0]);
        } else {
            System.out.println("No command line argument provided.");
        }

        try {
            System.out.println("\n---- 2. DataInputStream ----");
            DataInputStream dis = new DataInputStream(System.in);
            System.out.print("Enter something (DataInputStream): ");
            String disInput = dis.readLine(); // Deprecated, just for demonstration
            System.out.println("You entered: " + disInput);

            System.out.println("\n---- 3. BufferedReader ----");
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Enter something (BufferedReader): ");
            String brInput = br.readLine();
            System.out.println("You entered: " + brInput);

            System.out.println("\n---- 4. Scanner ----");
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter something (Scanner): ");
            String scInput = sc.nextLine();
            System.out.println("You entered: " + scInput);

            System.out.println("\n---- 5. Console ----");
            Console console = System.console();
            if (console != null) {
                String consoleInput = console.readLine("Enter something (Console): ");
                System.out.println("You entered: " + consoleInput);
            } else {
                System.out.println("Console not available (Run in terminal to use Console).");
            }

            System.out.println("\n---- 6. FileInputStream ----");
            FileOutputStream fos = new FileOutputStream("sample1.txt");
            fos.write("This is a FileInputStream example.".getBytes());
            fos.close();

            FileInputStream fis = new FileInputStream("sample1.txt");
            int i;
            System.out.print("Reading from sample1.txt: ");
            while ((i = fis.read()) != -1) {
                System.out.print((char) i);
            }
            fis.close();

            System.out.println("\n\n---- 7. FileReader ----");
            FileWriter fw = new FileWriter("sample2.txt");
            fw.write("This is a FileReader example.");
            fw.close();

            FileReader fr = new FileReader("sample2.txt");
            System.out.print("Reading from sample2.txt: ");
            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
            fr.close();

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}







