package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 *Count the number of positive numbers.
 * How many loops will be needed is a decision  that
 * happens @runtime.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class PositivesCountApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int positives = 0;

        System.out.println("Plesae enter a number: ");
        num = scanner.nextInt();

        //Διαβάζει μέχρι να βρεί αρνητικο ακέραιο (sentinel)
        while (num >= 0) {
            positives++;
            System.out.println("Please enter a number: ");
            num = scanner.nextInt();
        }

        System.out.println("The count of positive numbers is: " + positives);

    }
}
