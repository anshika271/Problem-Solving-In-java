import java.util.Base64;

public class main6 {
    public static void main(String[] args) {
        String str = "V2VsY29tZSBpbiBqYXZhIHdvcmxk";
        System.out.println("Encoded String is: " + str);


        byte[] actualByte = Base64.getDecoder().decode(str);
        String decodedStr = new String(actualByte);

        System.out.println("Decoded String: " + decodedStr);
    }
}
