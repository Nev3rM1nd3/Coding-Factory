package gr.aueb.cf.cf9.ch4;

import java.util.Scanner;

/**
 *Ο χρήστης εισάγει τα base και power και το πρόγραμμα υπολογίζει
 * το base^power, π.χ. 2^10 = 1024.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class PowerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int power = 0;
        int base = 0;
        int result = 1;

        System.out.println("Εισάγετε 2 αριθμούς: ");
        base = scanner.nextInt();
        power = scanner.nextInt();

        for (int i = 1; i <= power; i++) {
            result *= base;
        }
        System.out.println(base + "^" + power + "=" + result);
    }
}
