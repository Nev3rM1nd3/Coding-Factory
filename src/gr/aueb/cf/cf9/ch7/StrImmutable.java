package gr.aueb.cf.cf9.ch7;

/**
 *Strings are cached in S.C.P (String Constant Pull) or Return Area,
 * for efficiency.
 * Strings are immutable in order to be secure.
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrImmutable {
    public static void main(String[] args) {
        String str1 = "Coding";
        String str2 = "Coding";

        str2 = "Factory";
        System.out.println(str1);
        System.out.println(str2);
    }
}
