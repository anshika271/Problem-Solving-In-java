public class person {
    int age;
    String name;
    person( String isname,int isage){
       // this.name=name;
       // this.age=age;
        name=isname;
        age=isage;
    }
    void display(){
        System.out.println("student name is" +" "+name+" " + "student age is "+age);
    }

    public static void main(String[] args) {
        person s1=new person("Anshika Mishra",20);
        s1.display();
    }
}
