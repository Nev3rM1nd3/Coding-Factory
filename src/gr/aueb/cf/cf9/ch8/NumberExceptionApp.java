package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

/**
 * Συμβαίνει το {@link NumberFormatException} όταν
 * αποτυγχάνει η {@link Integer#parseInt(String)}.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class NumberExceptionApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputStr = "";
        int num = 0;

        System.out.println("Please enter a number: ");
        //inputStr = scanner.nextLine();
        while (!isInteger(inputStr = scanner.nextLine())) {
            System.out.println("Οι χαρακτήρες είναι μη αποδεκτοί");
        }

        num = Integer.parseInt(inputStr);
        System.out.println("The number is: " + num);
    }

    /**
     * Checks if the String is Integer
     * @param str   the String to check
     * @return true if the string is integer, false otherwise
     */
    public static boolean isInteger(String str) {
        return str.matches("-?[0-9]+");          // '?' μπορεί να υπάρχει 0 ή 1 φορές

    }
}
