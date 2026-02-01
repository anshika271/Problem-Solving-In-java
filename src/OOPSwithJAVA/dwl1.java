package OOPSwithJAVA;

public class dwl1 {
    public static class student{ //its a classs also  // here i have just created a khud ka data type that is student joki alg alg type ka data store kar sakega
        String name;
        int rollNo;
        double percenatge;
    }
    public static void main(String[] args){
        student x=new student();   //these 10,11,12,13 lines are considerd as object
        x.name="Anshika Mishra";  // using dot operator(.)
        x.percenatge=20.233;
        x.rollNo=53;
//        System.out.println(x.name);
        student y=new student();  // this is second object
        y.name="ritik";
        y.rollNo=53;
        y.percenatge=46.344;
    }
}

// difference between array and class is ==>array ham tab use krte hain jab ek hi type ka data ho,and class tab use krte hai jab multiple attribute ho
// array ek predefine data type hai jabki class ek user define data type hai
// jaisa ki ham janet hai ki ham ek statement use krte the==>Scanner sc=new Scanner(System.in) ye scanner bhi ek built in class hai jo input lene k liye use hota hai

