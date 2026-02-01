package OOPsinJava;

public class oops{
    public static class  Student{      //we can say we have created our own datatype
        String name;
        int age;
        int roln;
        double percenatge;

    }
    public static void main(String[] args) {
      Student x=new Student();  //x nam ka  bada object(dabba) banaya or usme sare information save kar diya
      x.name="Anshika Mishra";
      x.age=21;
      x.roln=53;
      x.percenatge=92.02;
       // System.out.println(x);
        System.out.println(x.name);
    }
}
