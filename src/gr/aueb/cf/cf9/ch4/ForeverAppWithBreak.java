package gr.aueb.cf.cf9.ch4;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class ForeverAppWithBreak {
    public static void main(String[] args) {
        int count = 0;

        for (;;) {
            System.out.print("Forever");
            count++;
            if (count % 10 == 0) System.out.println();
            if (count == 100) break;
        }
    }
}
