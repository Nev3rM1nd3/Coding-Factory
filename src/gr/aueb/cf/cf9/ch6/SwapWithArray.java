package gr.aueb.cf.cf9.ch6;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class SwapWithArray {
    public static void main(String[] args) {
        int[] arr = {1, 2};

        System.out.println("arr[0]" + arr[0]);
        System.out.println("arr[1]" + arr[1]);
        swap(arr);
        System.out.println("arr[0]" + arr[0]);
        System.out.println("arr[1]" + arr[1]);
    }

    /**
     * swaps the values of the first two elements of the array
     * @param arr   the input arry
     */
    public static void swap(int[] arr) {
        if (arr.length != 2) return;

        int tmp = arr[0];
        arr[0] = arr[1];
        arr[1] = tmp;
    }
}
