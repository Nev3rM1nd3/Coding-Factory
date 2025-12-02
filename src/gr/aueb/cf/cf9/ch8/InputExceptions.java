package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

/**
 * To {@link java.util.InputMismatchException} συμβαίνει
 * όταν ο {@link java.util.Scanner} αποτυγχάνει να διαβάσει
 * τον σωστό τύπο δεδομένων
 * @author Nev3rM1nd
 * @version 1.0
 */
public class InputExceptions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;

        System.out.println("Please enter one int: ");
        //num = scanner.nextInt();

        while (!scanner.hasNextInt()) {
            System.out.println("Μη αποδεκτοί χαρακτήρες");
            scanner.nextLine();
        }
        num = scanner.nextInt();
        System.out.println("Num: " + num);
    }

}
