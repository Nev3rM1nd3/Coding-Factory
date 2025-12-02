package gr.aueb.cf.cf9.review.challenges;

/**
 * Δοθέντος ενός {@link String} επιστρέφει ένα String
 * που αποτελεί επανάληψη του αρχικού String, n φορές.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class RepeatedString {

    public static void main(String[] args) {

    }

    public static String repeatedString(String s, int n) {
        //return s.repeat(n);
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(i);
        }
        return sb.toString();
    }
}
