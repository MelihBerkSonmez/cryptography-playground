public class TestMain {
    public static void main(String[] args) {

        String original = "Hello, world!";
        int shiftAmount = 13;
        String encrypted = CaesarEncrypter.encryptString(original, shiftAmount);

        System.out.println(encrypted);

        String decrypted = CaesarDecrypter.decryptString(encrypted, shiftAmount);

        System.out.println(decrypted);
        System.out.printf("Is the original string (%s) equals to the decrypted string (%s): %b", original, decrypted, original.equals(decrypted));
    }
}
