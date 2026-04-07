import java.util.Scanner;

public class SubstitutionCipher {
    // The standard alphabet reference
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 26-letter substitution key: ");
        String key = sc.nextLine().toLowerCase();
        System.out.print("Enter text: ");
        String text = sc.nextLine().toLowerCase();

        String encrypted = encrypt(text, key);
        String decrypted = decrypt(encrypted, key);

        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
        sc.close();
    }

    /**
     * Replaces standard letters with the corresponding index in the key.
     */
    private static String encrypt(String text, String key) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                result.append(key.charAt(c - 'a'));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    /**
     * Finds the encrypted letter in the key and maps it back to the standard alphabet.
     */
    private static String decrypt(String text, String key) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                result.append(ALPHABET.charAt(key.indexOf(c)));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
