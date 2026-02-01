//import java.util.*;
//
//class Student {
//    int roll;
//    String name;
//
//    Student(int roll, String name) {
//        this.roll = roll;
//        this.name = name;
//    }
//
//    public String toString() {
//        return roll + " " + name;
//    }
//}
//
//// Comparator to sort by name
//class NameSort implements Comparator<Student> {
//    public int compare(Student s1, Student s2) {
//        return s1.name.compareTo(s2.name);
//    }
//}
//
//public class Example {
//    public static void main(String[] args) {
//        ArrayList<Student> list = new ArrayList<>();
//        list.add(new Student(3, "Rahul"));
//        list.add(new Student(1, "Ankit"));
//        list.add(new Student(2, "Neha"));
//
//        Collections.sort(list, new NameSort()); // uses compare()
//
//        for (Student s : list) {
//            System.out.println(s);
//        }
//    }
//}
//


class Engine {
    void start() {
        System.out.println("Engine started");
    }
}

class Car {
    Engine engine;

    // Engine is injected through constructor
    Car(Engine engine) {
        this.engine = engine;
    }

    void drive() {
        engine.start();
        System.out.println("Car is moving");
    }
}

public class Example {
    public static void main(String[] args) {
        Engine e = new Engine();
        Car car = new Car(e); // ✅ injecting dependency
        car.drive();
    }
}

