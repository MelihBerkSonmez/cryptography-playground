/**
 * A static auxiliary class that
 * uses Caesar's Cipher to encrypt messages.
 */
public class CaesarEncrypter {
    private static final int shiftingAmount = 3;

    /**
     * @return Returns to the encrypted String
     */
    public static String encryptMessage(String original) {
        char[] originalChars = original.toCharArray();
        char[] shiftedValues = new char[originalChars.length];

        for (int i=0; i< originalChars.length; i++) {
            shiftedValues[i] = (char) (originalChars[i] + 3);
        }

        return new String(shiftedValues);
    }
}
