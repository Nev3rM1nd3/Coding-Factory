package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 *Count the number of interations
 * When the user inserts -1
 * the while-do loop will stop
 * @author Nev3rM1nd
 * @version 1.0
 */
public class IterationCountApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int iterations = 0;

        //Είσοδος Δεδομένων
        System.out.println("Please enter a number:");
        num = scanner.nextInt();

        //Επεξεργασία δεδομένων
        while (num != -1) {
            iterations++;
            System.out.println("Please enter a number:");
            num = scanner.nextInt();
        }

        //Εκτύπωση Αποτελεσμάτων
        System.out.println("The count of iterations is: " + iterations);
    }
}
