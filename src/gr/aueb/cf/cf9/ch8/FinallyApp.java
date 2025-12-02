package gr.aueb.cf.cf9.ch8;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class FinallyApp {

    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);       //Resource
        int num = 0;

//        try {
//            num = scanner.nextInt();
//            System.out.println("num = " + num);
//        }catch (InputMismatchException e) {
//            System.out.println("Error: " + e.getMessage());
//            e.printStackTrace();
//        }finally {
//            try {
//                if (scanner != null) {
//                    scanner.close();
//                }
//            }catch (Exception e) {
//                System.out.println("Error: " + e.getMessage());
//                e.printStackTrace();
//            }
//        }

        try (Scanner scanner = new Scanner(System.in)) {        //try with resources
            num = scanner.nextInt();
            System.out.println("num = " + num);
        }catch (InputMismatchException e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
