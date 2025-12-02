package gr.aueb.cf.cf9.ch6;

import javax.sound.midi.Soundbank;

/**
 *Traverse an array. Διάσχιση επίσκεψη και εκτύπωση
 * @author Nev3rM1nd
 * @version 1.0
 */
public class Traverse {

    public static void main(String[] args) {
        int[] arr1 = new int[5];
        int[] grades = {10, 9, 8, 7, 6};
        int[] scores = new int[] {100, 90, 80, 70, 60};

        //traverse
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }
        for (int i = 0; i < grades.length; i++) {
            System.out.println(grades[i]);
        }
        for (int i =0; i < scores.length; i++) {
            System.out.println(scores[i]);
        }
        //Enhanced for
        for (int grade : grades) {
            System.out.println(grade);
        }
        for (int score : scores) {
            System.out.println(score + " ");
        }
    }
}
