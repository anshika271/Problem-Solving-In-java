// Parent class
//class Car {
//    void run() {
//        System.out.println("Car is good Vehical");
//    }
//}
//
//// Child class
//class brand extends Car {
//    void fav() {
//        System.out.println("BMW is my favrouit Car");
//    }
//}
//
//// Main class
//public class singleInheritance {
//    public static void main(String[] args) {
//        brand d = new brand();
//        d.run();  // Inherited from Animal
//        d.fav(); // Defined in Dog
//    }
//}



//class Animal {
//    void eat() {
//        System.out.println("This animal eats food.");
//    }
//}
//
//
//class Dog extends Animal {
//    void bark() {
//        System.out.println("The dog barks.");
//    }
//}
//
//
//class Puppy extends Dog {
//    void weep() {
//        System.out.println("The puppy weeps.");
//    }
//}
//
//// Main class
//public class singleInheritance {
//    public static void main(String[] args) {
//        Puppy p = new Puppy();
//        p.eat();
//        p.bark();
//        p.weep();
//    }
//}


// Person class
class Person {
    // Private instance variables
    private String name;
    private int age;
    private String country;

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age
    public void setAge(int age) {
        this.age = age;
    }

    // Getter for country
    public String getCountry() {
        return country;
    }

    // Setter for country
    public void setCountry(String country) {
        this.country = country;
    }
}

// Main class to test Person
public class singleInheritance {
    public static void main(String[] args) {
        // Create a new Person object
        Person person = new Person();

        // Set values using setter methods
        person.setName("Anshika");
        person.setAge(21);
        person.setCountry("INDIA");

        // Get and display values using getter methods
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Country: " + person.getCountry());
    }
}
