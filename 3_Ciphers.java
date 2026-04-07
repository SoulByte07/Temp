import java.util.Scanner;

public class Ciphers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text for Caesar Cipher: ");
        String text = sc.nextLine();
        System.out.print("Enter shift key: ");
        int shift = sc.nextInt();
        sc.nextLine(); 

        StringBuilder caesarEnc = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isLowerCase(c) ? 'a' : 'A';
                caesarEnc.append((char) (((c - base + shift) % 26) + base));
            } else {
                caesarEnc.append(c);
            }
        }
        System.out.println("Caesar Encrypted: " + caesarEnc);

        System.out.print("Enter 26-letter substitution alphabet: ");
        String subKey = sc.nextLine().toLowerCase();
        System.out.print("Enter text for Substitution Cipher: ");
        String subText = sc.nextLine().toLowerCase();
        
        StringBuilder subEnc = new StringBuilder();
        for (char c : subText.toCharArray()) {
            if (Character.isLetter(c)) {
                subEnc.append(subKey.charAt(c - 'a'));
            } else {
                subEnc.append(c);
            }
        }
        System.out.println("Substitution Encrypted: " + subEnc);

        System.out.print("Enter 4-letter key for 2x2 Hill Cipher: ");
        String hillKeyText = sc.nextLine().toUpperCase();
        System.out.print("Enter even-length text for Hill Cipher: ");
        String hillText = sc.nextLine().toUpperCase();

        int[][] keyMatrix = {
            {hillKeyText.charAt(0) - 'A', hillKeyText.charAt(1) - 'A'},
            {hillKeyText.charAt(2) - 'A', hillKeyText.charAt(3) - 'A'}
        };

        StringBuilder hillEnc = new StringBuilder();
        for (int i = 0; i < hillText.length(); i += 2) {
            int p1 = hillText.charAt(i) - 'A';
            int p2 = hillText.charAt(i + 1) - 'A';
            int c1 = (keyMatrix[0][0] * p1 + keyMatrix[0][1] * p2) % 26;
            int c2 = (keyMatrix[1][0] * p1 + keyMatrix[1][1] * p2) % 26;
            hillEnc.append((char) (c1 + 'A')).append((char) (c2 + 'A'));
        }
        System.out.println("Hill Encrypted: " + hillEnc);
        sc.close();
    }
}
