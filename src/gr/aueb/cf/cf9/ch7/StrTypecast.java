package gr.aueb.cf.cf9.ch7;

import java.util.Scanner;

/**
 *From String to int
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrTypecast {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String lexeme = "";
        int num = 0;

        System.out.println("Please enter an interger: ");
        lexeme = scanner.nextLine();
        num = Integer.parseInt(lexeme);         //Integer.parseInt(String)

        System.out.println("The number is: " + num);
    }
}
