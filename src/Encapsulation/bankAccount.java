package Encapsulation;

public class bankAccount {
    private String Bankname;
    private double balance;
    private String name;


 public  void deposit(double amount){

     if(balance<=100){
         System.out.println("you can not deposit");
     }

 }
 public void withdraw(double amount){
if(balance<0){
    System.out.println("you can not withdraw");
}
 }

    public String getBankname() {
        return Bankname;
    }

    public void setBankname(String bankname) {
        Bankname = bankname;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}