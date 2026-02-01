public class constructorChaining {
    int id;
    String name;
    String designation;
    String DOB;

    constructorChaining(int age) {
        this.id = age;
        System.out.println("Constructor 1: ID = " + id);
    }

    constructorChaining(String name, int id) {
        this(id);
        this.name = name;
        System.out.println("Constructor 2: Name = " + name + ", ID = " + id);
    }

    constructorChaining(String name, String designation, int id) {
        this(name, id);
        this.designation = designation;
        System.out.println("Constructor 3: Name = " + name + ", Designation = " + designation + ", ID = " + id);
    }

    constructorChaining(String name, int id, String DOB) {
        this(name, id);
        this.DOB = DOB;
        System.out.println("Constructor 4: Name = " + name + ", ID = " + id + ", DOB = " + DOB);
    }

    public void display() {
        System.out.println("Displaying: ID = " + id + ", Name = " + name + ", Designation = " + designation + ", DOB = " + DOB);
    }

    public static void main(String[] args) {
        constructorChaining obj1 = new constructorChaining(12);
        obj1.display();

        System.out.println();

        constructorChaining obj2 = new constructorChaining("Anshika Mishra", 53);
        obj2.display();

        System.out.println();

        constructorChaining obj3 = new constructorChaining("Anshika Mishra", "Software Engineer", 53);
        obj3.display();

        System.out.println();

        constructorChaining obj4 = new constructorChaining("Anshika", 45, "12/10/2000");
        obj4.display();
    }
}
