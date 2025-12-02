package gr.aueb.cf.cf9.ch7;

import java.util.Scanner;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrTrim{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String firstName = "";

        System.out.println("Please enter your firstname: ");
        firstName = scanner.nextLine().trim(); //chaining

        System.out.println(firstName);          //trimmed
    }
}
