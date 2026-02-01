class Pyramid {
    synchronized void draw_pyramid(char c) {
        for (int i = 1; i < 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }

    static class A extends Thread {
        Pyramid P;
        A(Pyramid P) {
            this.P = P;
        }
        public void run() {
            P.draw_pyramid('$');
        }
    }

    static class B extends Thread {
        Pyramid P;
        B(Pyramid P) {
            this.P = P;
        }
        public void run() {
            P.draw_pyramid('#');
        }
    }

    public static void main(String[] args) {
        Pyramid P = new Pyramid();
        A obj1 = new A(P);
        B obj2 = new B(P);
        obj1.start();
        obj2.start();
    }
}
