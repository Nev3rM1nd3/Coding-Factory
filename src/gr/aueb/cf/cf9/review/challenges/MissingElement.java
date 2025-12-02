package gr.aueb.cf.cf9.review.challenges;

/**
 * Έστω ένας πίνακας με n στοιχεία από 1 εώς n+1
 * για παράδειγμα [1, 2, 3, 5]
 * Βρείτε το στοιχείο που λείπει.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class MissingElement {

    public static void main(String[] args) {

    }

    public static int findMissingElement(int[] arr) {
        int expectedSum = 0;
        int actualSum = 0;
        int n = 0;

        n = arr.length;
        expectedSum = (n * (n +1)) / 2;

        for (int item : arr) {
            actualSum += item;
        }
        return expectedSum - actualSum;
    }
}
