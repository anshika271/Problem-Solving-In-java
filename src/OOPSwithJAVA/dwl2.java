package OOPSwithJAVA;
//we can create a class in different file but package should be same

public class dwl2 {
    public static class student{
        String name;
        int roll;
        double percentage;
    }
    public static void num(student x){
        System.out.println(x.name);
        System.out.println(x.percentage);
    }
    public static void main(String[] args) {
student x=new student();
x.name="anshika";
x.roll=43;
x.percentage=233.2;
num(x);
    }
}
