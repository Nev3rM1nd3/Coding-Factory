package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * Ο Χρηστης δινει την ηλικία του σε έτη ( έστω ακέραιος)
 * και το πρόγραμμα επιστρέφει την ηλικία σε ημερες, όπου
 * θεωρούμαι οτι ένα έτος  = 365 μερες. Για παράδειγμα αν δοθεί
 * ηλικία 20 ετών, το αποτέλεσμα ειναι 7300 ημέρες
 */
public class YearsToDays {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        final int DAYS_IN_YEARS = 365;
        int intputAgeInYears = 0;
        int ageInDays = 0;

        System.out.println("Παρακαλώ εισάγεται την ηλικία σας");
        intputAgeInYears = scanner.nextInt();
        ageInDays = intputAgeInYears * DAYS_IN_YEARS;
        System.out.printf("Ηλικία σε έτη %d, ηλικία σε ημέρες %d%n", intputAgeInYears, ageInDays);
    }

}
