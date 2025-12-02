package gr.aueb.cf.cf9.ch7;

/**
 *Formating primitives to strings
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrFormat {
    public static void main(String[] args) {
        char row = 'B';
        int col = 1;

        String seat = String.format("%c%02d", row, col);
        System.out.println(seat);
    }
}
