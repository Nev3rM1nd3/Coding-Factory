package gr.aueb.cf.cf9.review.mid_level;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class EvenApp {
    public static void main(String[] args) {
        int num = 10;
        boolean result = even(num);
        System.out.println(result);
    }
    public static boolean even(int num) {
        return num  % 2 == 0;
    }
}
