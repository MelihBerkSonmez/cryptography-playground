public class CaesarDecrypter {

    /**
     * Assumes the decryptedString is shifted by `shiftedAmount` and encrypts it
     * by simply reverting the shifting.
     *
     * @return decrypted string
     */
    public static String decryptString(String encryptedString, int shiftedAmount) {
        char[] shiftedChars = encryptedString.toCharArray();
        char[] originalCharsValues = new char[shiftedChars.length];

        for (int i=0; i< shiftedChars.length; i++) {
            originalCharsValues[i] = (char) (shiftedChars[i] - shiftedAmount);
        }

        return new String(originalCharsValues);
    }
}
