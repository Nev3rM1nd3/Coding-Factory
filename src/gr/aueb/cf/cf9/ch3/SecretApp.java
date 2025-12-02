package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 *Ο χρήστης προσπαθεί να μαντέψει ενα secret number.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class SecretApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int SECRET = 42;
        int num = 0;

        System.out.println("Προσπάθησε να μαντέψεις το νούμερο: ");
        num = scanner.nextInt();

        if (num == SECRET){
            System.out.println("Μπράβο το βρήκες!");
        } else {
            System.out.println("Δυστυχώς δεν το βρήκες.");
        }
    }
}
