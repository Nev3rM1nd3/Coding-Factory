package gr.aueb.cf.cf9.ch7;

/**
 *Δήλωση και αρχικοποίηση (population)
 * ενός {@link String}
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StringInit {
    public static void main(String[] args) {
        String s1 = "Athens";                //popular
        String s2 = new String("Athens");   //not popular
        String s3 = "";
        String s4 = null;
        boolean isEmpty;

       // isEmpty = s3.length() == 0;
        isEmpty = s3.isEmpty();

        System.out.println(s1);
        System.out.println("Length: " + s1.length());
        System.out.printf("City: %s%n", s1);
    }
}
