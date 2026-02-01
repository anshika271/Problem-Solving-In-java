
// Person class
class Person3 {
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
public class person3 {
    public static void main(String[] args) {
        // Create a new Person object
        Person3 person = new Person3();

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

