package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει ένα ακέραιο που συμβολίζει μια θερμοκρασία.
 * Και το πρόγραμμα υπολογίζει αν η θερμοκρασία είναι < 0
 * τότε μια μεταβλητή γίνεται true αλλιώς γίνεται false.
 */
public class TemperatureApp {
    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner scanner = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        // Εισαγωγή δεδομένων
        System.out.println("Παρακαλώ εισάγεται μια θερμοκρασία");
        temperature = scanner.nextInt();

        // Επεξεργασσία δεδομένων
        isTempBelowZero = temperature < 0;

        // Εκτύπωση των αποτελεσμάτων
        System.out.println("Η θερμοκρασία είναι μικρότερη απο 0: " + isTempBelowZero);
    }
}
