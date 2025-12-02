package gr.aueb.cf.cf9.ch6;

/**
 * Όταν κάνουμε copy references τότε,
 * το copy ονομάζεται shallow και έχει side effects
 * @author Nev3rM1nd
 * @version 1.0
 */
public class ArrayShallowCopy {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int[] arrCopy = arr;              //Shallow copy - αντιγραφεί δείκτη όχι περιεχομένου

        arrCopy[0] = 1000;
        System.out.println(arr[0]);    //
    }
}
