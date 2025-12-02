package gr.aueb.cf.cf9.ch8;

/**
 * Null pointer exception demo
 * @author Nev3rM1nd
 * @version 1.0
 */
public class Npe {

    public static void main(String[] args) {
        String s;

        s = getOneOrNull();

        if (s == null) {
            System.out.println("s is null");
            return;
        }
        System.out.println(s.length());
    }
    public static String getOneOrNull() {
        return null;
    }
}
