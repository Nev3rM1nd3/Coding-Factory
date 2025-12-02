package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * Διαβάζει 2 ακεραίους σπο το stdin (keyboard)
 * και υπολογιζει το αποτελεσμα.
 * @author Nev3rM1nd
 */
public class AddScannerApp {
    public static void main(String[] args) {

        // Δηλωση και αρχικοποιηση μεταβλητων
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        // Εντολες
        System.out.println("Παρακαλώ εισάγετε δύο ακεραίους:");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();
        sum =  num1 + num2;

        //Εκτυπωση αποτελεσματων
        System.out.printf("Το άθροισμα των %d και %d είναι ισο με %d%n", num1, num2, sum);
    }
}
