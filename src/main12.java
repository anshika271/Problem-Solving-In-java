import java.util.*;
class Eployee{
    int id;
    String name;
    float sal;
    Eployee(int id,String name,float sal){
        this.id=id;
        this.name=name;
        this.sal=sal;
    }
}

public class main12 {
    public static void main(String[] args) {
        ArrayList<Eployee>arr=new ArrayList<Eployee>();
        arr.add(new Eployee(10,"Anshika",1000.00f));
        arr.add(new Eployee(20,"Mishra",2000.00f));
       // arr.add(50);
     arr.forEach(i-> System.out.println(i.name+" "+i.id+" "+i.sal));
    }
}
