package gr.aueb.cf.cf9.ch4;

/**
 *Εκτυπώνει 10 οριζόντια αστεράκια με for
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StarsHorizontalApp {
    public static void main(String[] args) {
        //Εκτυπώνει 10 οριζόντια αστεράκια
        for (int i = 1; i <= 10; i++) {
            System.out.print("*");
        }
        //Εκτυπώνει 10 κάθετα αστεράκια
        for (int i = 1; i <= 10; i++) {
            System.out.println("*");
        }
        //Εκτυπώνει 10 χ 10 αστεράκια
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //Εκτυπώνει αστεράκια με αύξουσα σειρά
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //Εκτυπώνει αστεράκια με φθίνουσα σειρά
        for (int i = 10; i >= 1; i--) {
            for (int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
