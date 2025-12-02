package gr.aueb.cf.cf9.review.challenges;

import java.util.Scanner;

/**
 * Διαθέντος ενός string, μετατρέπει σε κεφαλαία-πεζά
 * εναλλάξ. Παράδειγμα: coding -> CoDiNg
 * @author Nev3rM1nd
 * @version 1.0
 */
public class UpperLowerCaseApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        String inputStr = " ";
        char ch = ' ';

        //Είσοδος δεδομένων
        System.out.println("Παρακαλώ εισάγεται ένα string");
        inputStr = scanner.nextLine();

        //Επεξεργασία - Business
        for (int i = 0; i < inputStr.length(); i++) {
            ch = inputStr.charAt(i);
            if (Character.isLetter(ch)) {
                ch = i % 2 == 0 ? Character.toUpperCase(ch) : Character.toLowerCase(ch);
                sb.append(ch);
            }
        }
        System.out.println(sb);
    }
}
