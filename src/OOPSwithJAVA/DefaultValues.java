package OOPSwithJAVA;

public class DefaultValues {
    public static class Student{
        int roll;
        String name;
        double percenatge;
    }

    public static void main(String[] args) {
        Student x=new Student();
        System.out.println(x.name);
        System.out.println(x.percenatge);
        System.out.println(x.roll);
        // when we did not initialized value and print that then by default some value is print then its called default value


    }

}
