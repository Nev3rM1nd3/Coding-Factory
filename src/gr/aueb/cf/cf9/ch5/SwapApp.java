package gr.aueb.cf.cf9.ch5;

/**
 *Ορίζουμε μια μέθοδο void swap(int a, int b) η οποία θα ανταλλάσει
 * αμοιβαία τις τιμές a, b
 * @author Nev3rM1nd
 * @version 1.0
 */
public class SwapApp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.printf("a = %d, b = %d%n", a, b);
        swap(a,b);

        System.out.printf("a = %d, b = %d%n", a, b);
    }

    /**
     * swaps two numbers
     * @param a     first number
     * @param b     second number
     */
    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
    }
}
