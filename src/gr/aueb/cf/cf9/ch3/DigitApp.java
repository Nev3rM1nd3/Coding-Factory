package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 *Υπολογίζει το πλήθος των ψηφίων ενός ακεραίου
 * Για παράδειγμα αν ο ακέραιος είναι ο 178, το πλήθος των ψηφίων είναι 3.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class DigitApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int digits = 0;
        int inputNum = 0;

        System.out.println("Please enter a number:");
        num = scanner.nextInt();

        inputNum = num;
        do {
            digits++;
            num /= 10; // num = num / 10;
        }while (num > 0);

        System.out.println("The number of digits of " + inputNum + " is: " + digits);
    }
}
