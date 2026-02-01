class Bank {
    // Method to calculate interest, takes rate as argument
    void interestCalculation(double rate) {
        System.out.println("Bank Interest Calculation at rate: " + rate + "%");
    }
}

// Derived class IDBI
class IDBI extends Bank {
    // Overriding the interestCalculation method
    @Override
    void interestCalculation(double rate) {
        double interest = 100000 * rate / 100; // Assuming principal is 100000
        System.out.println("IDBI Interest: " + interest + " at rate " + rate + "%");
    }
}

// Derived class PNB
class PNB extends Bank {
    // Overriding the interestCalculation method
    @Override
    void interestCalculation(double rate) {
        double interest = 200000 * rate / 100; // Assuming principal is 200000
        System.out.println("PNB Interest: " + interest + " at rate " + rate + "%");
    }
}






public class BankInterestDemo {
    public static void main(String[] args) {
        Bank bank; // Reference of Bank type

        // Using IDBI object
        bank = new IDBI();
        bank.interestCalculation(6.5); // Passing rate

        // Using PNB object
        bank = new PNB();
        bank.interestCalculation(7.2); // Passing rate
    }
}
