package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * The user inserts the weight in kilogramms of a given weight and the program calculates
 * the weight in gramms
 *
 */
public class KiloToGrams {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int KILOGRAMS = 1000;
        int weightInKilograms = 0;
        int weightInGrams = 0;

        System.out.println("Παρακαλώ εισάγεται το βάρος σας σε κιλά.");
        weightInKilograms = scanner.nextInt();
        weightInGrams = weightInKilograms * KILOGRAMS;

        System.out.printf("Το βάρος σε γραμμάρια των %d κιλών ειναι: %,d γραμμάρια", weightInKilograms, weightInGrams);
    }
}
