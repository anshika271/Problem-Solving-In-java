public class methodInterface {
    public static void main(String[] args) {
        intr obj=(str)->{
            System.out.println("converted String:");
            System.out.println(str.toUpperCase());
        };
        obj.convertToUpper("hello World");
    }
}
