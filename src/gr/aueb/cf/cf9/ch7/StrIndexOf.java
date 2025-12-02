package gr.aueb.cf.cf9.ch7;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrIndexOf {
    public static void main(String[] args) {
        String cf = "Coding Factory";

        int positionOfO = cf.indexOf("o"); //1
        System.out.println(positionOfO);
        int positionOfNextO = cf.indexOf("o", 2); //11
        System.out.println(positionOfNextO);

        int positionOfLastO = cf.indexOf("o");      //11
        System.out.println(positionOfLastO);

    }
    //Μέθοδος που να επιστρέφει την κατάληξη ενός ονόματος ενός αρχείου.
    //coding.txt
    public static String getExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf(".") + 1);

    }
}
