package gr.aueb.cf.cf9.ch2;

import java.util.Locale;
import java.util.Scanner;
import java.util.concurrent.SynchronousQueue;

/**
 * Cal Hours to Minutes and Seconds for a given number of hours.
 * The user inserts the number of hours and the program calculates
 * the number of minutes and the number of seconds. For instance
 * if the user inserts 1 hour, the program will calculate 60 minutes
 * and 3600 seconds.
 *
 */
public class HoursToMin {
    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση
        Scanner scanner = new Scanner(System.in);
        int hours = 0;
        int minutes = 0;
        int seconds = 0;
        final int HOURS_TO_MINUTES = 60;
        final int HOURS_TO_SECONDS = 3600;

        // Εντολές
        // Πάρε input του χρήστη
        System.out.println("Please insert the number of hours:");
        hours = scanner.nextInt();

        // Επεξεργασία του input -- expressions
        minutes = hours * HOURS_TO_MINUTES;
        seconds = hours * HOURS_TO_SECONDS;

        // Δώσε στον χρήστη το αποτέλεσμα
        System.out.printf("The number of hours in minutes is %d%n", minutes);
        System.out.printf("The number of hours in seconds is %,d%n", seconds);

    }


}
