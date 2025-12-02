package gr.aueb.cf.cf9.ch3;

/**
 *  Δίνουμε αρχική τιμή, τελική τιμή και βήμα αύξησης και υπολογίζει
 *  το πλήθος των επαναλήψεων.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class GenericWhileApp {
    public static void main(String[] args) {
        int i = 1;
        int endVal = 10;

        while (i <= endVal){
            System.out.println("i = " + i);
            i++;
        }
        System.out.println("Επαναλήψεις / Loops / Interations: " + (i -1));
    }
}

