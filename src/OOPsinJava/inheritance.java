package OOPsinJava;
class Animal{
    void eat(){
        System.out.println("Animal can eat");
    }
    void sleep(){
        System.out.println("Animal can sleep");
    }
}
 class bird extends Animal{
    void eat(){
        System.out.println("Birds can eat");
    }
    void sleep(){
        System.out.println("birds can sleep");
    }
 }
public class inheritance {
    public static void main(String[] args) {
        Animal d=new Animal();
        bird b=new bird();
        b.sleep();
        b.eat();
        d.eat();
        d.sleep();
    }

}
