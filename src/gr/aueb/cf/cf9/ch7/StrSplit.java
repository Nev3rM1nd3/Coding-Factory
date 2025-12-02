package gr.aueb.cf.cf9.ch7;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrSplit {
    public static void main(String[] args) {
        String s = "Athens University of Economics and Buisness";
        String[] tokens;

        tokens = s.split(" ");

        for (String token : tokens) {
            System.out.println(token);
        }
    }
}
