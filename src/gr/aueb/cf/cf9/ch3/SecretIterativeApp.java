package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 *Επαναληπτικα ο χρήστης εισάγει ακεραίους και προσπαθεί να μαντέψει το secret number.
 * @author Nev3rM1nd
 * @version 1.0
 */
public class SecretIterativeApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int SECRET = 42;
        int num = 0;

        while (true) {
            System.out.println("Please guess the secret number");
            num = scanner.nextInt();

         //   if (num == SECRET) {
         //       System.out.println("You guessed the secret number!!");
         //       break;
         //   } else {
         //       System.out.println("Wrong answer! Try again!");
           // }

            if (num != SECRET) {
                System.out.println("Wrong answer! Try again!");
                continue;  //Returns to while
            }
            System.out.println("You guessed the secret number!!");
            break;
        }

    }
}
