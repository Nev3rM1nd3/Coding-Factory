package gr.aueb.cf.cf9.ch7;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrEtc {
    public static void main(String[] args) {

        //Traverse an array
        String s = "Coding Factory";

        for (char ch : s.toCharArray()) {
            System.out.println(ch + " ");
        }
        System.out.println("\u2764");
    }
    //Replace
    String firsName = "Maria-Helen";
    String simpleName = firsName.replace("-", " ");

    //Concat
    String lastName = "Smith";
    String fullName1 = firsName + " " + lastName;
    String fullName2 = firsName.concat(" ").concat(lastName);
}
