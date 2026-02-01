public class methodOverloading {
    public int fun(int a,int b){
        return a+b;
    }
    public double fun(double a,double b){
        return a*b;
    }
    public double fun(int a,int b,int c){
        return ((a*b)/c);
    }
    public void fun(int a,int b,double c){
        System.out.println((a%b)*c);
    }
    public double fun( double a,int b){
       return a/b;
    }

    public static void main(String[] args) {
        methodOverloading obj= new methodOverloading();
        System.out.println(obj.fun(2,3));
        System.out.println(obj.fun(2.5,3));
        System.out.println(obj.fun(2.4,3.8));
       obj.fun(2,3 ,4.5);
        System.out.println(obj.fun(2,3,5));
    }
}
