package gr.aueb.cf.cf9.ch7;

/**
 *Μετατρέπει σε lower case και σε uppercase
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrUpperLower {
    public static void main(String[] args) {
        String s1 = "Athens";
        String s2 = "athens";

        //equalsIgnoreCase() με normalisation σε uppercase
        boolean isEqual = s1.toUpperCase().equals(s2.toUpperCase());
        boolean isEqual2 = s1.toLowerCase().equals(s2.toLowerCase());
    }
}
