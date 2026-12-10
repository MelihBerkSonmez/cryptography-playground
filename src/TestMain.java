public class TestMain {
    public static void main(String[] args) {

        String original = "Hello, world!";
        String encrypted = CaesarEncrypter.encryptMessage(original);

        System.out.println(encrypted);

    }
}
