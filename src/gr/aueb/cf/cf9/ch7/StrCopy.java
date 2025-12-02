package gr.aueb.cf.cf9.ch7;

/**
 *Αντιγραφή strings γίνεται με αντιγραφή δεικτών γιατί τα strings είναι immutable.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrCopy {
    public static void main(String[] args) {
        String s1 = "Coding";
        String s2 = s1;     //copy

        s2 = "Factory";

        System.out.println(s1);
        System.out.println(s2);
        traverse(s1);

        //Substring
        String s3 = s1.substring(1);        //oding
        String s4 = s1.substring(1,3);      //od

    }
    //Traverse char by char με substring
    public static void traverse(String s) {
        for (int i = 0; i < s.length(); i++) {
            System.out.print(s.substring(i, i + 1) + " ");
        }
    }
}
