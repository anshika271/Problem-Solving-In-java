public class prime {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Enter input from command line.");
            return;
        }

        int num = Integer.parseInt(args[0]);

        boolean isPrime = true;
        if (num <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }
    }
}
