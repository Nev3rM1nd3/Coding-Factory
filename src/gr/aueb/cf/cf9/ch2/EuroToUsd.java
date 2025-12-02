package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * Ένα πρόγραμμα το οποίο λαμβάνει από τον χρήστη ένα ποσό (ακέραιος) σε ευρώ και το
 * μετατρέπει σε δολάρια ΗΠΑ με βαση μια ισοτιμία. Για παράδειγμα αν ο χρήστης δώσει
 * 100 ευρώ και η ισοτιμία ειναι 1 Euro = 99 USA cents, τότε τα συνολικά USA cents είναι
 * 9900 και αυτό αντιστοιχεί σε 99 USA dollars και 0 USA cents.
 * @author PanosMouzoulas
 */
public class EuroToUsd {
    public static void main(String[] args) {

        //Δήλωση και Αρχικοποίηση μεταβλητών
        Scanner scanner = new Scanner(System.in);
        final int EUROS_TO_DOLLARS_CONVERSION = 99;
        int inputEuros = 0;
        int totalUsaCents = 0;
        int usaDollars = 0;
        int usaCents = 0;

        //Data input
        System.out.println("Παρακαλώ πληκτρολογείστε το ποσό σε Ευρώ που θέλετε να μετατρέψετε:");
        inputEuros = scanner.nextInt();

        //Data processing - Expressions
        totalUsaCents = inputEuros * EUROS_TO_DOLLARS_CONVERSION;
        usaDollars = totalUsaCents / 100;
        usaCents = totalUsaCents % 100;

        //Data Output
        System.out.printf("Τα ποσό των %d ευρώ αντιστοιχέι σε %d δολάρια και %d cents ",inputEuros, usaDollars, usaCents);
    }
}
