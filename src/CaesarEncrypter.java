/**
 * A static auxiliary class that
 * uses Caesar's Cipher to encrypt messages.
 */
public class CaesarEncrypter {

    /**
     * Shifts the original string characters by `shiftAmount`
     *
     * @return Returns to the encrypted String
     */
    public static String encryptString(String original, int shiftAmount) {
        char[] originalChars = original.toCharArray();
        char[] shiftedValues = new char[originalChars.length];

        for (int i=0; i< originalChars.length; i++) {
            shiftedValues[i] = (char) (originalChars[i] + shiftAmount);
        }

        return new String(shiftedValues);
    }
}
