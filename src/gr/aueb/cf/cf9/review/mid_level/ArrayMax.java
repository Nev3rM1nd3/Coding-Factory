package gr.aueb.cf.cf9.review.mid_level;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class ArrayMax {

    public static void main(String[] args) {

    }

    public static int  findMax(int[] arr) {
        if (arr == null || arr.length == 0) return Integer.MIN_VALUE;
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }
}
