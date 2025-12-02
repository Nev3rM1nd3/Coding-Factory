package gr.aueb.cf.cf9.review.challenges;

/**
 * Κρυπτογράφηση με μετατροπή των χαρακτήρων σε ακεραίους
 * @author Nev3rM1nd
 * @version 1.0
 */
public class CryptographyApp {

    public static void main(String[] args) {
        String s = "Coding Factory";
        final int KEY = 256;
        System.out.println(cipher(s, KEY));
        System.out.println(decipher(cipher(s, KEY), KEY));

    }

    public static String cipher(String s, int key) {
        int previousCipher;
        int cipher;
        StringBuilder chipherArray = new StringBuilder();

        previousCipher = s.charAt(0);
        chipherArray.append(previousCipher);
        chipherArray.append(" ");

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == '#') {
                chipherArray.append("-1");
                break;
            }
            cipher = (s.charAt(i) + previousCipher) % key;
            chipherArray.append(cipher);
            chipherArray.append(" ");
            previousCipher = cipher;
        }
        return chipherArray.toString();
    }

    public static String decipher(String s, int key) {
        StringBuilder decipherArray = new StringBuilder();
        String[] tokens = s.split(" ");
        char decipher;
        int cipher;

        int previousCipher = Integer.parseInt(tokens[0]);
        decipher = (char) previousCipher;
        decipherArray.append(decipher);

        for (int i = 1; i < tokens.length; i++) {
            if (tokens[i].equals("-1")) {
                decipherArray.append('#');
                break;
            }
            cipher = Integer.parseInt(tokens[i]);
            decipher = (char) ((cipher - previousCipher + key) % key);
            decipherArray.append(decipher);
            previousCipher = cipher;
        }
        return decipherArray.toString();
    }
}
