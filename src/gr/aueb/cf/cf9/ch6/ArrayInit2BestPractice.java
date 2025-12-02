package gr.aueb.cf.cf9.ch6;

/**
 *Unsized array initialisation 2.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class ArrayInit2BestPractice {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};    //unsized initialisation

        System.out.println(arr[0]);                     //first element
        System.out.println(arr.length);                 //array length
        System.out.println(arr[arr.length -1]);         //last element
    }
}
