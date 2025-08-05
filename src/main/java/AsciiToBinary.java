import java.nio.charset.StandardCharsets;

public class AsciiToBinary {
    public static void main(String... args) {
        byte[] bytes = args[0].getBytes(StandardCharsets.UTF_8);
        System.out.println("Ascii:  " + args[0]);
        System.out.println("Binary: ");
        for (byte b: bytes) {
            System.out.printf("%02x ", b);
        }
    }
}
