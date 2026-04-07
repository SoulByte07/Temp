import java.util.Scanner;

public class CaesarCipher {
    /**
     * Handles both encryption and decryption of a string using a shift key.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter shift key (integer): ");
        int shift = sc.nextInt();
        
        // Encrypt the text
        String encrypted = process(text, shift);
        // Decrypt by shifting backwards (26 - shift)
        String decrypted = process(encrypted, 26 - (shift % 26));
        
        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
        sc.close();
    }

    /**
     * Shifts alphabet characters by the specified amount.
     */
    private static String process(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isLowerCase(c) ? 'a' : 'A';
                result.append((char) (((c - base + shift) % 26) + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
