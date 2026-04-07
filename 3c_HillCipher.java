import java.util.Scanner;

public class HillCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 4-letter key (e.g., DDCF): ");
        String keyStr = sc.nextLine().toUpperCase();
        System.out.print("Enter even-length text: ");
        String text = sc.nextLine().toUpperCase();

        // Convert the 4-letter key into a 2x2 matrix
        int[][] key2D = {
            {keyStr.charAt(0) - 'A', keyStr.charAt(1) - 'A'},
            {keyStr.charAt(2) - 'A', keyStr.charAt(3) - 'A'}
        };

        String encrypted = encrypt(text, key2D);
        System.out.println("Encrypted: " + encrypted);

        // Generate the inverse matrix for decryption
        int[][] invKey = getInverse(key2D);
        if (invKey != null) {
            String decrypted = encrypt(encrypted, invKey);
            System.out.println("Decrypted: " + decrypted);
        } else {
            System.out.println("Decryption failed: Key matrix is not invertible modulo 26.");
        }
        sc.close();
    }

    /**
     * Multiplies letter pairs by the provided matrix modulo 26.
     */
    private static String encrypt(String text, int[][] key) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            int p1 = text.charAt(i) - 'A';
            int p2 = text.charAt(i + 1) - 'A';
            int c1 = (key[0][0] * p1 + key[0][1] * p2) % 26;
            int c2 = (key[1][0] * p1 + key[1][1] * p2) % 26;
            result.append((char) (c1 + 'A')).append((char) (c2 + 'A'));
        }
        return result.toString();
    }

    /**
     * Calculates the modular inverse of a 2x2 matrix for decryption.
     */
    private static int[][] getInverse(int[][] key) {
        int det = (key[0][0] * key[1][1] - key[0][1] * key[1][0]) % 26;
        if (det < 0) det += 26;
        
        int invDet = -1;
        for (int i = 1; i < 26; i++) {
            if ((det * i) % 26 == 1) {
                invDet = i;
                break;
            }
        }
        if (invDet == -1) return null; // No inverse exists

        int[][] inv = new int[2][2];
        inv[0][0] = (key[1][1] * invDet) % 26;
        inv[0][1] = (-key[0][1] * invDet) % 26;
        inv[1][0] = (-key[1][0] * invDet) % 26;
        inv[1][1] = (key[0][0] * invDet) % 26;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if (inv[i][j] < 0) inv[i][j] += 26;
            }
        }
        return inv;
    }
}
