interface B{
    public void display();
    default public void show(){
        System.out.println("interface two method");
    }
}